package me.vehbi.countrybattles.util;

public final class NumberUtil {
    public static String formatNumber(long number) {
        if (number < 1000) {
            return String.valueOf(number);
        } else if (number < 1000000) {
            return String.format("%.2fk", number / 1000.0);
        } else if (number < 1000000000) {
            return String.format("%.2fm", number / 1000000.0);
        } else {
            return String.format("%.2fb", number / 1000000000.0);
        }
    }

    public static String withCommas(long number) {
        return String.format("%,d", number);
    }
}
