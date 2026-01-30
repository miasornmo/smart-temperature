package com.example;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        double celsius = 25.0; // Exempel på temperatur i Celsius

        // Konverterar temperaturen till Fahrenheit och Kelvin
        System.out.println(celsius + "°C = " + TemperatureUtils.celsiusToFahrenheit(celsius) + "°F");
        System.out.println(celsius + "°C = " + TemperatureUtils.celsiusToKelvin(celsius) + "K");

        // Klassificerar temperaturen enligt definierade gränsvärden
        System.out.println("Classification: " + TemperatureUtils.classifyTemperature(celsius));


        // Skapar ett objekt av TemperatureAnalyzer för att hantera listor av temperaturer
        TemperatureAnalyzer analyzer = new TemperatureAnalyzer();

        // Lista med exempelvärden, där ett är ogiltigt (under absoluta nollpunkten)
        List<Double> readings = List.of(22.3, 23.1, 22.8, 22.9, -280.0);

        // Filtrerar bort ogiltiga temperaturer
        List<Double> validReadings = analyzer.filterInvalid(readings);
        System.out.println("\nValid readings: " + validReadings);

        // Sorterar de giltiga temperaturerna i stigande ordning
        System.out.println("Sorted readings: " + analyzer.sortAscending(validReadings));

        // Beräknar medelvärde
        System.out.println("Average: " + analyzer.average(validReadings));

        // Kontrollerar om avläsningarna är stabila (skillnaden < 1°C)
        System.out.println("Stable (<1°C diff)? " + analyzer.isStable(validReadings, 1.0));

        // Klassificerar en lista av temperaturer (mixed, mostly warm, mostly cold)
        System.out.println("Classification: " + analyzer.classifyList(List.of(10.0, 15.0, 30.0, 32.0)));

        // Exempel på användning konverteringsmetoden
        double converted = TemperatureUtils.convert(100, Scale.CELSIUS, Scale.KELVIN);
        System.out.println("\n100°C i Kelvin = " + converted);

    }
}
