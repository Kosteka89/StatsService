package ru.netology.stats;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StatsServiceTest {

    private final int[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
    private final StatsService service = new StatsService();

    @Test
    void shouldCalculateSum() {
        int expected = 180;
        int actual = service.sum(sales);
        assertEquals(expected, actual);
    }

    @Test
    void shouldCalculateAverage() {
        double expected = 15.0;
        double actual = service.average(sales);
        assertEquals(expected, actual, 0.01);
    }

    @Test
    void shouldFindMaxSalesMonth() {
        int expected = 8;
        int actual = service.maxSalesMonth(sales);
        assertEquals(expected, actual);
    }

    @Test
    void shouldFindMinSalesMonth() {
        int expected = 9;
        int actual = service.minSalesMonth(sales);
        assertEquals(expected, actual);
    }

    @Test
    void shouldCountMonthsBelowAverage() {
        int expected = 5;
        int actual = service.countBelowAverage(sales);
        assertEquals(expected, actual);
    }

    @Test
    void shouldCountMonthsAboveAverage() {
        int expected = 5;
        int actual = service.countAboveAverage(sales);
        assertEquals(expected, actual);
    }
}