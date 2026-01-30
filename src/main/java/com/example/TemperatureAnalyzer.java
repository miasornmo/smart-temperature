package com.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TemperatureAnalyzer {

    public double average(List<Double> temps) { // Beräknar medelvärde av temperaturer

        if (temps == null || temps.isEmpty()) { // Kontrollerar att listan inte är tom eller null
            throw new IllegalArgumentException("Temperature list cannot be empty");
        }

        double sum = 0.0; // Summerar alla temperaturer
        for (int i = 0; i < temps.size(); i++) {
            sum += temps.get(i);
        }

        return sum / temps.size(); // Returnerar medelvärdet
    }

    public double max(List<Double> temps) { // Returnerar det högsta temperaturvärdet i listan

        if (temps == null || temps.isEmpty()) {
            throw new IllegalArgumentException("Temperature list cannot be empty");
        }

        double max = Double.NEGATIVE_INFINITY; // Startar med lägsta möjliga värde
        for (int i = 0; i < temps.size(); i++) {
            double t = temps.get(i);
            if (t > max) {
                max = t;
            }
        }

        return max;
    }

    public double min(List<Double> temps) { // Returnerar det lägsta temperaturvärdet i listan
        if (temps == null || temps.isEmpty()) {
            throw new IllegalArgumentException(("Temperature list cannot be empty"));
        }

        double min = Double.POSITIVE_INFINITY; // Startar med högsta möjliga värde
        for (int i = 0; i < temps.size(); i++) {
            double t = temps.get(i);
            if (t < min) {
                min = t;
            }
        }

        return min;
    }

    public boolean isStable(List<Double> temps, double threshold) { // Avgör om temperaturerna är stabila inom ett givet tröskelvärde
        if (temps == null || temps.size() < 2) { // Krävs minst två värden för att kunna jämföra
            return false;
        }
         // Beräknar skillnaden mellan högsta och lägsta värde
        double max = max(temps);
        double min = min(temps);
        double diff = max - min;

        if (diff <= threshold) { // Temperaturen anses stabil om skillnaden är inom tröskeln
            return true;
        }
        else {
            return false;
        }
    }

    public List<Double> filterInvalid(List<Double> temps) { // Filtrerar bort ogiltiga temperaturvärden
        if (temps == null) {
            throw new IllegalArgumentException("Temperature list cannot be null");
        }

        List<Double> valid = new ArrayList<Double>(); // Skapar ny lista för giltiga värden
        for (int i = 0; i < temps.size(); i++) {
            Double t = temps.get(i);
            if (t != null && t >= -273.15) { // Behåller endast värden över absoluta nollpunkten
                valid.add(t);
            }
        }

        return valid;
    }

    public List<Double> sortAscending(List<Double> temps) { // Returnerar en sorterad kopia av listan i stigande ordning
        if (temps == null) {
            throw new IllegalArgumentException("Temperature list cannot be null");
        }

        List<Double> sorted = new ArrayList<Double>(temps); // Skapar kopia av listan så originalet inte ändras
        Collections.sort(sorted);
        return sorted;
    }

    public String classifyList(List<Double> temps) { // Klassificerar listan baserat på andelen varma temperaturer
        if (temps == null || temps.isEmpty()) {
            throw new IllegalArgumentException("Temperature list cannot be empty");
        }

        int warmCount = 0; // Räknar hur många värden som är >= 25 grader
        for (int i = 0; i < temps.size(); i++) {
            Double t = temps.get(i);
            if (t >= 25) {
                warmCount++;
            }
        }

        double ratio = (double) warmCount / temps.size(); // Beräknar andelen varma värden

        // Klassificerar baserat på gränsvärden
        if (ratio > 0.7) {
            return "mostly warm";
        }
        else if (ratio < 0.3) {
            return "mostly cold";
        }
        else {
            return "mixed";
        }
    }
}
