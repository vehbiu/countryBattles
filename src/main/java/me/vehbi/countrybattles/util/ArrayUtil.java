package me.vehbi.countrybattles.util;

import java.util.List;
import java.util.Random;

public final class ArrayUtil {
    private final static Random random = new Random();
    public static <T> T random(List<T> array) {
        return array.get(random.nextInt(array.size()));
    }
}
