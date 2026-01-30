package com.example;

public class TemperatureUtils {

    // Konverterar ett temperaturvärde mellan de olika skalorna Celsius, Fahrenheit och Kelvin

    public static double convert(double value, Scale from, Scale to) {
        if (from == to) { // Om skalorna är samma behövs ingen konvertering, värdet returneras direkt
            return value;
        }

        double celsius = 0.0; // Temporär variabel för att hålla mellanresultatet i Celsius

        // Först konverteras ingångsvärdet till Celsius
        if (from == Scale.CELSIUS) {
            celsius = value; // Inget görs om värdet redan är i Celsius
        }
        else if (from == Scale.FAHRENHEIT) {
            celsius = fahrenheitToCelsius(value); // Använder hjälpfunktion för att konvertera
        }
        else if (from == Scale.KELVIN) {
            celsius = value - 273.15; // Formel för Kelvin till Celsius
        }

        // Därefter konverteras Celsiusvärdet till önskad skala
        if (to == Scale.CELSIUS) {
            return celsius;
        }
        else if (to == Scale.FAHRENHEIT) {
            return celsiusToFahrenheit(celsius);
        }
        else if (to == Scale.KELVIN) {
            return celsiusToKelvin(celsius);
        }

        // Borde aldrig hamna här men returnerar originalvärdet som fallback
        return value;
    }



    // Omvandlar Celsius till Fahrenheit
    public static double celsiusToFahrenheit(double celsius) {
        validate(celsius, "Celsius");
        return (celsius * 9 / 5) + 32;
    }


    // Omvandlar Fahrenheit till Celsius
    public static double fahrenheitToCelsius(double fahrenheit) {
        validate(fahrenheit, "Fahrenheit");
        return (fahrenheit - 32) * 5 / 9;
    }


    // Omvandlar Celsius till Kelvin
    public static double celsiusToKelvin(double celsius) {
        validate(celsius, "Celsius");
        return celsius + 273.15;
    }


    // Klassificerar temperaturen
    public static String classifyTemperature(double celsius) {
        if (celsius < 0) {
            return "freezing";
        }
        else if (celsius < 15) {
            return "cold";
        }
        else if ( celsius < 30) {
            return "warm";
        }
        else {
            return "hot";
        }
    }


    // Avrundar ett värde till ett givet antal decimaler
    public static double roundToPrecision(double value, int decimals) {
        if (decimals < 0) {
            throw new IllegalArgumentException("Decimals must be non-negative");
        }
        double factor = Math.pow(10, decimals);
        return Math.round(value * factor) / factor;
    }


    // Säkerställer att temperaturen inte är under absoluta nollpunkten
    private static void validate(double value, String scale) {
        double min = Double.NEGATIVE_INFINITY;

        if (scale.equals("Celsius")) {
            min = -273.15;
        }
        else if (scale.equals("Fahrenheit")) {
            min = -459.67;
        }
        if (value < min) {
            throw new IllegalArgumentException(scale + " below absolute zero: " + value);
        }
    }
}
