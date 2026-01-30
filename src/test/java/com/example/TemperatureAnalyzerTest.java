package com.example;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class TemperatureAnalyzerTest {

    TemperatureAnalyzer analyzer = new TemperatureAnalyzer(); // Skapar instans av klassen

    @Test // Testar att average() beräknar korrekt medelvärde för en normal lista
    void testAverage() {
        assertEquals(22.775, analyzer.average(List.of(22.3, 23.1, 22.8, 22.9)), 0.001);
    }

    @Test // Verifierar att average() kastar exception vid tom lista
    void testAverageThrowsOnEmptyList() {
        assertThrows(IllegalArgumentException.class, () -> analyzer.average(List.of()));
    }

    @Test // Testar att max() returnerar det högsta värdet i listan
    void testMax() {
        assertEquals(23.1, analyzer.max(List.of(22.3, 23.1, 22.8)));
    }

    @Test // Testar att min() returnerar det lägsta värdet i listan
    void testMin() {
        assertEquals(22.3, analyzer.min(List.of(22.3, 23.1, 22.8)));
    }

    @Test // Testar isStable() när skillnaden mellan värdena är inom tröskeln
    void testIsStableTrue() {
        assertTrue(analyzer.isStable(List.of(22.3, 22.4, 22.5), 1.0));
    }

    @Test // testar isStable() när skillnaden överstiger tröskelvärdet
    void testIsStableFalse() {
        assertFalse(analyzer.isStable(List.of(22.3, 25.0), 1.0));
    }

    @Test // Testar att filterInvalid() tar bort temperaturer under absoluta nollpunkten
    void testFilterInvalidRemovesTooLowValues() {
        List<Double> readings = List.of(22.3, -280.0, 23.1);
        assertEquals(List.of(22.3, 23.1), analyzer.filterInvalid(readings));
    }

    @Test // Testar att sortAscending() sorterar värden i stigande ordning
    void testSortAscending() {
        List<Double> readings = List.of(23.1, 22.3, 22.8);
        assertEquals(List.of(22.3, 22.8, 23.1), analyzer.sortAscending(readings));
    }

    @Test // Testar klassificering när majoriteten av värdena är varma
    void testClassifyListMostlyWarm() {
        assertEquals("mostly warm", analyzer.classifyList(List.of(25.0, 30.0, 28.0)));
    }

    @Test // Testar klassificering när majoriteten av värdena är kalla
    void testClassifyListMostlyCold() {
        assertEquals("mostly cold", analyzer.classifyList(List.of(10.0, 15.0, 20.0)));
    }

    @Test // Testar klassificering när värdena är blandade
    void testClassifyListMixed() {
        assertEquals("mixed", analyzer.classifyList(List.of(10.0, 25.0, 30.0)));
    }

    @Test // Verifierar att sortAscending() hanterar tom lista korrekt
    void testSortAscendingWithEmptyList() {
        assertEquals(List.of(), analyzer.sortAscending(List.of()));
    }

    @Test // Testar att isStable() returnerar false för tom lista
    void testIsStableWithEmptyListReturnsFalse() {
        assertFalse(analyzer.isStable(List.of(), 1.0));
    }

    @Test // Testar stabilitet när alla värden är exakt lika
    void testIsStableWithEqualValues() {
        assertTrue(analyzer.isStable(List.of(20.0, 20.0), 0.0));
    }

    @Test // Verifierar att average() kastar exception vid null-lista
    void testAverageThrowsOnNullList() {
        assertThrows(IllegalArgumentException.class, () -> analyzer.average(null));
    }

    @Test // Verifierar att max() kastar exception vid null-lista
    void testMaxThrowsOnNullList() {
        assertThrows(IllegalArgumentException.class, () -> analyzer.max(null));
    }

    @Test // Verifierar att min() kastar exception vid null-lista
    void testMinThrowsOnNullList() {
        assertThrows(IllegalArgumentException.class, () -> analyzer.min(null));
    }

    @Test // Verifierar att filterInvalid() kastar exception vid null-lista
    void testFilterInvalidThrowsOnNullList() {
        assertThrows(IllegalArgumentException.class, () -> analyzer.filterInvalid(null));
    }

    @Test // Verifierar att sortAscending() kastar exception vid null-lista
    void testSortAscendingThrowsOnNullList() {
        assertThrows(IllegalArgumentException.class, () -> analyzer.sortAscending(null));
    }

    @Test // Verifierar att classifyList() kastar exception vid null-lista
    void testClassifyListThrowsOnNullList() {
        assertThrows(IllegalArgumentException.class, () -> analyzer.classifyList(null));
    }

    @Test // testar gränsfallet där skillnaden är exakt lika med tröskelvärdet
    void testIsStableWithExactThreshold() {
        assertTrue(analyzer.isStable(List.of(20.0, 21.0), 1.0));
    }

    @Test // Verifierar att classifyList() kastar exception vid tom lista
    void testClassifyListThrowsOnEmptyList() {
        assertThrows(IllegalArgumentException.class, () -> analyzer.classifyList(List.of()));
    }
}
