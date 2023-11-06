package me.vehbi.countrybattles.powerup;

import me.vehbi.countrybattles.country.Country;
import me.vehbi.countrybattles.powerup.impl.RandomDamage;

import java.util.List;

public abstract class PowerUp {
//    public static String NAME = "PowerUp";
    private static final String name = "PowerUp";

    public final String getName() {
        return name;
    }

    public abstract void execute(Country against);

    public PowerUp() {}
    public String toString() {
        return name;
    }

    public static PowerUp getByName(String name) {
        // store `RandomDamage` without creating new instance, and store in an array
        switch (name) {
            case RandomDamage.name -> {
                return new RandomDamage();
            }

        }
        return null;
    }

}
