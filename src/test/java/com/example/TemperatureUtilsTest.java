package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TemperatureUtilsTest {

    // Temperaturkonverteringar

    @Test // Testar konvertering från Celsius till Fahrenheit
    void testCelsiusToFahrenheit() {
        assertEquals(32.0, TemperatureUtils.celsiusToFahrenheit(0), 0.001);
        assertEquals(212.0, TemperatureUtils.celsiusToFahrenheit(100), 0.001);
    }

    @Test // Testar konvertering från Fahrenheit till Celsius
    void testFahrenheitToCelsius() {
        assertEquals(0.0, TemperatureUtils.fahrenheitToCelsius(32), 0.001);
        assertEquals(100.0, TemperatureUtils.fahrenheitToCelsius(212), 0.001);
    }

    @Test // Testar konvertering från Celsius till Kelvin
    void testCelsiusToKelvin() {
        assertEquals(273.15, TemperatureUtils.celsiusToKelvin(0), 0.001);
        assertEquals(373.15, TemperatureUtils.celsiusToKelvin(100), 0.001);
    }

    // Generell konverteringsmetod

    @Test // Testar att convert() hanterar konvertering mellan olika skalor korrekt
    void testConvertBetweenScales() {
        assertEquals(100.0,
                TemperatureUtils.convert(100, Scale.CELSIUS, Scale.CELSIUS));
        assertEquals(212.0,
                TemperatureUtils.convert(100, Scale.CELSIUS, Scale.FAHRENHEIT), 0.001);
        assertEquals(373.15,
                TemperatureUtils.convert(100, Scale.CELSIUS, Scale.KELVIN), 0.001);
    }

    @Test // Testar fler konverteringskombinationer mellan skalor
    void testConvertAllScenarios() {
        // Kelvin till Celsius
        assertEquals(-273.15,
                TemperatureUtils.convert(0, Scale.KELVIN, Scale.CELSIUS), 0.001);

        // Fahrenheit till Kelvin
        assertEquals(255.372,
                TemperatureUtils.convert(0, Scale.FAHRENHEIT, Scale.KELVIN), 0.001);

        // Kelvin till Fahrenheit
        assertEquals(-459.67,
                TemperatureUtils.convert(0, Scale.KELVIN, Scale.FAHRENHEIT), 0.01);
    }

    // Temperaturklassificering

    @Test // Testar klassificering av temperaturer i olika intervall
    void testClassifyTemperature() {
        assertEquals("freezing", TemperatureUtils.classifyTemperature(-10));
        assertEquals("cold", TemperatureUtils.classifyTemperature(10));
        assertEquals("warm", TemperatureUtils.classifyTemperature(20));
        assertEquals("hot", TemperatureUtils.classifyTemperature(35));
    }

    @Test // Testar klassificering vid exakta gränsvärden
    void testClassifyTemperatureAtBoundaries() {
        assertEquals("cold", TemperatureUtils.classifyTemperature(0));
        assertEquals("warm", TemperatureUtils.classifyTemperature(15));
        assertEquals("hot", TemperatureUtils.classifyTemperature(30));
    }

    // Avrundning

    @Test // Testar avrundning till angivet antal decimaler
    void testRoundToPrecision() {
        assertEquals(3.14,
                TemperatureUtils.roundToPrecision(3.14159, 2));
        assertEquals(3.0,
                TemperatureUtils.roundToPrecision(3.0, 0));
    }

    @Test // Verifierar att negativa antal decimaler ger exception
    void testRoundToPrecisionNegativeDecimalsThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> TemperatureUtils.roundToPrecision(3.14159, -1));
    }

    // Validering (absoluta nollpunkten)

    @Test // Testar att Celsiusvärden under absoluta nollpunkten inte tillåts
    void testValidateThrowsForBelowAbsoluteZeroCelsius() {
        assertThrows(IllegalArgumentException.class,
                () -> TemperatureUtils.celsiusToKelvin(-300));
    }

    @Test // Testar att Fahrenheitvärden under absoluta nollpunkten inte tillåts
    void testValidateThrowsForBelowAbsoluteZeroFahrenheit() {
        assertThrows(IllegalArgumentException.class,
                () -> TemperatureUtils.fahrenheitToCelsius(-500));
    }

    @Test // Testar att giltigt värde vid absoluta nollpunkten accepteras
    void testValidateDoesNotThrowForValidValues() {
        assertDoesNotThrow(() ->
                TemperatureUtils.fahrenheitToCelsius(-459.67)); // absoluta nollpunkten
    }
}
