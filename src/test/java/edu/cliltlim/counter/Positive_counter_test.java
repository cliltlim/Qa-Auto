package edu.cliltlim.counter;


import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.math.BigDecimal;
import java.math.RoundingMode;

import static java.math.BigDecimal.valueOf;

public class Positive_counter_test {

    @Test(description = "check discount", dataProvider = "discount")
    public void testDiscounter(BigDecimal cost, BigDecimal bonus, BigDecimal discount) {
        BigDecimal result = Counter.calculatePercent((cost), (bonus));
        Assert.assertTrue(result.compareTo(discount) == 0,
                "Final cost mismatch! Expected: " + discount + ", got: " + result);
    }

    @DataProvider(name = "discount")
    public Object[][] discount() {
        return new Object[][]{
                {valueOf(100), valueOf(0),   valueOf(1)},
                {valueOf(100), valueOf(100), valueOf(1)},
                {valueOf(100), valueOf(101), valueOf(3)},
                {valueOf(100), valueOf(200), valueOf(3)},
                {valueOf(100), valueOf(201), valueOf(5)},
                {valueOf(100), valueOf(500), valueOf(5)},
                {valueOf(100), valueOf(501), valueOf(10)}
        };
    }
    @Test(description = "check discount", dataProvider = "finalCost")
    public void testFinalCost(BigDecimal cost, BigDecimal discount, BigDecimal finalCost) {
        BigDecimal result = Counter.calculateFinalCost((cost), (discount));
        Assert.assertTrue(result.compareTo(finalCost) == 0,
                "Final cost mismatch! Expected: " + finalCost + ", got: " + result);
    }

    @DataProvider(name = "finalCost")
    public Object[][] finalCost() {
        return new Object[][]{
                {valueOf(100), valueOf(1), valueOf(99)},
                {valueOf(100), valueOf(3), valueOf(97)},
                {valueOf(100), valueOf(5), valueOf(95)},
                {valueOf(100), valueOf(10), valueOf(90)}

        };

    }
}
