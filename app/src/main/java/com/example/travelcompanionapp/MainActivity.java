package com.example.travelcompanionapp;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Spinner spinnerCategory, spinnerFrom, spinnerTo;
    private EditText etInputValue;
    private Button btnConvert;
    private TextView tvResult;

    private final String[] categories = {
            "Currency",
            "Fuel Efficiency",
            "Volume",
            "Distance",
            "Temperature"
    };

    private final String[] currencyUnits = {"USD", "AUD", "EUR", "JPY", "GBP"};
    private final String[] fuelUnits = {"mpg", "km/L"};
    private final String[] volumeUnits = {"Gallon (US)", "Liter"};
    private final String[] distanceUnits = {"Nautical Mile", "Kilometer"};
    private final String[] temperatureUnits = {"Celsius", "Fahrenheit", "Kelvin"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinnerCategory = findViewById(R.id.spinnerCategory);
        spinnerFrom = findViewById(R.id.spinnerFrom);
        spinnerTo = findViewById(R.id.spinnerTo);
        etInputValue = findViewById(R.id.etInputValue);
        btnConvert = findViewById(R.id.btnConvert);
        tvResult = findViewById(R.id.tvResult);

        setSpinnerData(spinnerCategory, categories);
        updateUnitSpinners("Currency");

        spinnerCategory.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {
                String selectedCategory = spinnerCategory.getSelectedItem().toString();
                updateUnitSpinners(selectedCategory);
                tvResult.setText("Converted value will appear here");
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {
            }
        });

        btnConvert.setOnClickListener(v -> performConversion());
    }

    private void setSpinnerData(Spinner spinner, String[] data) {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                data
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
    }

    private void updateUnitSpinners(String category) {
        switch (category) {
            case "Currency":
                setSpinnerData(spinnerFrom, currencyUnits);
                setSpinnerData(spinnerTo, currencyUnits);
                break;

            case "Fuel Efficiency":
                setSpinnerData(spinnerFrom, fuelUnits);
                setSpinnerData(spinnerTo, fuelUnits);
                break;

            case "Volume":
                setSpinnerData(spinnerFrom, volumeUnits);
                setSpinnerData(spinnerTo, volumeUnits);
                break;

            case "Distance":
                setSpinnerData(spinnerFrom, distanceUnits);
                setSpinnerData(spinnerTo, distanceUnits);
                break;

            case "Temperature":
                setSpinnerData(spinnerFrom, temperatureUnits);
                setSpinnerData(spinnerTo, temperatureUnits);
                break;
        }
    }

    private void performConversion() {
        String category = spinnerCategory.getSelectedItem().toString();
        String fromUnit = spinnerFrom.getSelectedItem().toString();
        String toUnit = spinnerTo.getSelectedItem().toString();
        String inputText = etInputValue.getText().toString().trim();

        if (TextUtils.isEmpty(inputText)) {
            etInputValue.setError("Please enter a value");
            Toast.makeText(this, "Input cannot be empty", Toast.LENGTH_SHORT).show();
            return;
        }

        double inputValue;
        try {
            inputValue = Double.parseDouble(inputText);
        } catch (NumberFormatException e) {
            etInputValue.setError("Please enter a valid number");
            Toast.makeText(this, "Non-numeric input is not allowed", Toast.LENGTH_SHORT).show();
            return;
        }

        if (fromUnit.equals(toUnit)) {
            tvResult.setText("No conversion needed. Result: " + formatResult(inputValue) + " " + toUnit);
            Toast.makeText(this, "Identity conversion selected", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!category.equals("Temperature") && inputValue < 0) {
            etInputValue.setError("Negative values are not allowed for this category");
            Toast.makeText(this, "Negative values are not allowed here", Toast.LENGTH_SHORT).show();
            return;
        }

        double result;

        switch (category) {
            case "Currency":
                result = convertCurrency(fromUnit, toUnit, inputValue);
                break;

            case "Fuel Efficiency":
                result = convertFuelEfficiency(fromUnit, toUnit, inputValue);
                break;

            case "Volume":
                result = convertVolume(fromUnit, toUnit, inputValue);
                break;

            case "Distance":
                result = convertDistance(fromUnit, toUnit, inputValue);
                break;

            case "Temperature":
                result = convertTemperature(fromUnit, toUnit, inputValue);
                break;

            default:
                Toast.makeText(this, "Invalid category selected", Toast.LENGTH_SHORT).show();
                return;
        }

        tvResult.setText("Converted Value: " + formatResult(result) + " " + toUnit);
    }

    private double convertCurrency(String from, String to, double value) {
        double usdValue;

        switch (from) {
            case "USD":
                usdValue = value;
                break;
            case "AUD":
                usdValue = value / 1.55;
                break;
            case "EUR":
                usdValue = value / 0.92;
                break;
            case "JPY":
                usdValue = value / 148.50;
                break;
            case "GBP":
                usdValue = value / 0.78;
                break;
            default:
                usdValue = value;
        }

        switch (to) {
            case "USD":
                return usdValue;
            case "AUD":
                return usdValue * 1.55;
            case "EUR":
                return usdValue * 0.92;
            case "JPY":
                return usdValue * 148.50;
            case "GBP":
                return usdValue * 0.78;
            default:
                return usdValue;
        }
    }

    private double convertFuelEfficiency(String from, String to, double value) {
        if (from.equals("mpg") && to.equals("km/L")) {
            return value * 0.425;
        } else if (from.equals("km/L") && to.equals("mpg")) {
            return value / 0.425;
        }
        return value;
    }

    private double convertVolume(String from, String to, double value) {
        if (from.equals("Gallon (US)") && to.equals("Liter")) {
            return value * 3.785;
        } else if (from.equals("Liter") && to.equals("Gallon (US)")) {
            return value / 3.785;
        }
        return value;
    }

    private double convertDistance(String from, String to, double value) {
        if (from.equals("Nautical Mile") && to.equals("Kilometer")) {
            return value * 1.852;
        } else if (from.equals("Kilometer") && to.equals("Nautical Mile")) {
            return value / 1.852;
        }
        return value;
    }

    private double convertTemperature(String from, String to, double value) {
        if (from.equals("Celsius") && to.equals("Fahrenheit")) {
            return (value * 1.8) + 32;
        } else if (from.equals("Fahrenheit") && to.equals("Celsius")) {
            return (value - 32) / 1.8;
        } else if (from.equals("Celsius") && to.equals("Kelvin")) {
            return value + 273.15;
        } else if (from.equals("Kelvin") && to.equals("Celsius")) {
            return value - 273.15;
        } else if (from.equals("Fahrenheit") && to.equals("Kelvin")) {
            double celsius = (value - 32) / 1.8;
            return celsius + 273.15;
        } else if (from.equals("Kelvin") && to.equals("Fahrenheit")) {
            double celsius = value - 273.15;
            return (celsius * 1.8) + 32;
        }
        return value;
    }

    private String formatResult(double value) {
        return String.format("%.2f", value);
    }
}