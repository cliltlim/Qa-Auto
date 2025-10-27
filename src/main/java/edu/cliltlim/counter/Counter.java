package edu.cliltlim.counter;


import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.Scanner;

import static java.math.BigDecimal.ZERO;
import static java.math.BigDecimal.valueOf;

public class Counter {
    /**
     *
     *
     * @return percent процент скидки в зависимости от количества бонусов
     */
    public static BigDecimal calculatePercent(BigDecimal cost, BigDecimal bonus) {
        if (cost.compareTo(ZERO) <= 0 || bonus.compareTo(ZERO) < 0) {
            throw new IllegalArgumentException("Cost and bonus cannot be negative!");
        }
        BigDecimal percent = null;
        if (bonus.compareTo(ZERO) >= 0 && bonus.compareTo(valueOf(100)) <= 0) {
            percent = valueOf(1);
        } else if (bonus.compareTo(valueOf(100)) > 0 && bonus.compareTo(valueOf(200)) <= 0) {
            percent = valueOf(3);
        } else if (bonus.compareTo(valueOf(200)) > 0 && bonus.compareTo(valueOf(500)) <= 0) {
            percent = valueOf(5);
        } else if (bonus.compareTo(valueOf(500)) > 0) {
            percent = valueOf(10);
        }
        return percent;
    }

    /**
     * @return discount размер скидки в рублях в зависимости от процента
     */
    public static BigDecimal calculateDiscountAmount(BigDecimal cost, BigDecimal bonus) {
        return cost.multiply(calculatePercent(cost, bonus))
                .divide(new BigDecimal(100), 2, RoundingMode.HALF_EVEN);
    }

    /**
     * @return финальную стоимость покупки после применения скидки
     */
    public static BigDecimal calculateFinalCost(BigDecimal cost, BigDecimal discount) {
        return cost.subtract(discount)
                .setScale(2, RoundingMode.HALF_EVEN);
    }

    /** Автомат принимает накопительные скидочные карты и при своем расчете учитывает количество баллов, по которому начисляет процент скидки:
     * От 0 до 100 баллов - скидка 1%
     * От 100 до 200 баллов - скидка 3 %
     * От 200 до 500 баллов - скидка 5%
     * От 500 баллов - скидка 10%
     * @cost стоимость покупки
     * @bonus количество бонусоы на карте
     * @return финальную стоимость покупки с учетом примененной скидки  и процент скидки
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BigDecimal cost = sc.nextBigDecimal();
        BigDecimal bonus = sc.nextBigDecimal();
        BigDecimal discount = calculateDiscountAmount(cost, bonus);
        BigDecimal finalCost = calculateFinalCost(cost, discount);

        System.out.println(
                finalCost.setScale(2, RoundingMode.HALF_EVEN) + " " +
                        calculatePercent(cost, bonus)
        );
    }
}

