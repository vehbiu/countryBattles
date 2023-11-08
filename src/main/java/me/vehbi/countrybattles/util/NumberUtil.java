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

    /**
     * Returns a random number between start and end
     * @param start The number to start with (inclusive)
     * @param end The number to end with (inclusive)
     * @return A random number between start and end
     */
    public static int randomBetween(int start, int end) {
        return (int) (Math.random() * (end - start + 1) + start);
    }
}
