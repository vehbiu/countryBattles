package me.vehbi.countrybattles.powerup;

import me.vehbi.countrybattles.country.Country;

public abstract class PowerUp {
    private final String name;

    public final String getName() {
        return name;
    }

    public abstract void execute(Country against);

    public PowerUp(String name) {
        this.name = name;
    }
    public String toString() {
        return name;
    }

}
