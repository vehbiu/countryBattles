package me.vehbi.countrybattles.util;

import java.util.List;
import java.util.Random;

public final class ArrayUtil {
    private final static Random random = new Random();

    public static <T> T getRandom(List<T> list) {
        if (list.isEmpty()) return null;
        return list.get(random.nextInt(list.size()));
    }
}
