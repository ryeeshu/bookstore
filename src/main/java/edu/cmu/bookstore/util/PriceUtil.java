package edu.cmu.bookstore.util;

import java.math.BigDecimal;

public class PriceUtil {

    private PriceUtil() {
    }

    public static boolean hasAtMostTwoDecimalPlaces(BigDecimal value) {
        if (value == null) {
            return false;
        }

        BigDecimal normalized = value.stripTrailingZeros();
        return normalized.scale() <= 2;
    }
}