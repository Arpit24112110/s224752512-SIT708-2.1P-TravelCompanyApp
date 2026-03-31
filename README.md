# Travel Companion App

## Overview
This project is an Android Travel Companion App developed for **SIT708 Pass Task 2.1**. The app is designed to help international travellers convert essential values quickly and easily.

The app supports conversion categories for:
- Currency
- Fuel Efficiency
- Volume
- Distance
- Temperature

This project was developed in **Android Studio** using **Java** and **XML**.

## Features
- Select conversion category using a spinner
- Select source unit/currency
- Select destination unit/currency
- Enter a value to convert
- Display converted result clearly

## Conversion Logic
The app uses the fixed values and formulas provided in the task sheet.

### Currency Conversion Rates
- 1 USD = 1.55 AUD
- 1 USD = 0.92 EUR
- 1 USD = 148.50 JPY
- 1 USD = 0.78 GBP

### Fuel Efficiency
- 1 Mile per Gallon (mpg) = 0.425 Kilometers per Liter (km/L)

### Volume
- 1 Gallon (US) = 3.785 Liters

### Distance
- 1 Nautical Mile = 1.852 Kilometers

### Temperature
- Fahrenheit = (Celsius × 1.8) + 32
- Celsius = (Fahrenheit − 32) / 1.8
- Kelvin = Celsius + 273.15

## Validation and Error Handling
This project includes validation required for **SIT708 Subtask 4**:
- Prevents empty input
- Prevents non-numeric input
- Handles identity conversion such as USD to USD
- Rejects invalid negative values for categories such as fuel efficiency
- Allows valid negative temperature conversion

## Project Structure
- `app/src/main/java/.../MainActivity.java` → main app logic
- `app/src/main/res/layout/activity_main.xml` → UI design
- `app/src/main/res/values/strings.xml` → app text resources

## Tools Used
- Android Studio
- Java
- XML
- GitHub
- Android device testing

## Demonstration
The app was tested on a physical Android device and demonstrated through a video submission as required in the task.

## Author
- Name: Arpit Mantri
- Unit: SIT708
- Task: Pass Task 2.1
