# Temperature Converter App

A simple GUI application written in Java that converts temperatures between Fahrenheit and Celsius.

## Features

- Convert Fahrenheit to Celsius
- Convert Celsius to Fahrenheit
- Clean, intuitive GUI interface
- Real-time conversion with button clicks
- Input validation and error handling

## Requirements

- Java 11 or higher
- Gradle 7.0 or higher (included via wrapper if available)

## Building the Application

To build the application, run:

```bash
gradle build
```

Or if you have the Gradle wrapper:

```bash
./gradlew build
```

## Running the Application

### Using Gradle

```bash
gradle run
```

Or:

```bash
./gradlew run
```

### Using the JAR file

After building, you can run the application directly:

```bash
java -jar build/libs/temperature-converter-1.0.0.jar
```

### Creating a Fat JAR

To create a standalone JAR with all dependencies:

```bash
gradle fatJar
```

Then run it:

```bash
java -jar build/libs/temperature-converter-1.0.0-all.jar
```

## Usage

1. Launch the application
2. Enter a temperature value in the text field
3. Click "°F → °C" to convert from Fahrenheit to Celsius
4. Click "°C → °F" to convert from Celsius to Fahrenheit
5. The result will be displayed below the buttons

## Formulas

- **Fahrenheit to Celsius**: `C = (F - 32) × 5/9`
- **Celsius to Fahrenheit**: `F = C × 9/5 + 32`

## Project Structure

```
temperature-converter/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── temperatureconverter/
│                   └── TemperatureConverterApp.java
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
└── README.md
```

## License

This project is open source and available for educational purposes.
