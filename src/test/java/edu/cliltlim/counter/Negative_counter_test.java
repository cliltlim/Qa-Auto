package edu.cliltlim.counter;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.math.BigDecimal;

import static java.math.BigDecimal.valueOf;

public class Negative_counter_test {
    @Test(
            description = "check negative bonus value",
            dataProvider = "negativeBonus",
            expectedExceptions = IllegalArgumentException.class
    )
    public void testNegativeBonus(BigDecimal cost, BigDecimal bonus) {
        Counter.calculatePercent(cost, bonus);
    }

    @DataProvider(name = "negativeBonus")
    public Object[][] negativeBonus() {
        return new Object[][]{
                {valueOf(100), valueOf(-1)},
                {valueOf(200), valueOf(-50)},
                {valueOf(0), valueOf(-10)}
        };
    }

    @Test(
            description = "check negative cost value",
            dataProvider = "negativeCost",
            expectedExceptions = IllegalArgumentException.class
    )
    public void testNegativeCost(BigDecimal cost, BigDecimal bonus) {
        Counter.calculatePercent(cost, bonus);
    }

    @DataProvider(name = "negativeCost")
    public Object[][] negativeCost() {
        return new Object[][]{
                {valueOf(-100), valueOf(1)},
                {valueOf(-200), valueOf(50)},
                {valueOf(0), valueOf(10)},
        };

    }
}
