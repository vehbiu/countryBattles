package me.vehbi.countrybattles.country;

import me.vehbi.countrybattles.store.Countries;

public final class Country {
    private final String name;
    private final Strength strength;
    private int armySize;
    private long budget;

    public Country(String name, long budget) {
        this.name = name;
        this.budget = budget;
        strength = null;
    }
}
