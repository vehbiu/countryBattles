package me.vehbi.countrybattles.powerup.impl;

import me.vehbi.countrybattles.country.Country;
import me.vehbi.countrybattles.powerup.PowerUp;

public class RandomDamage extends PowerUp {
    public final static String NAME = "Random Damage";
    public RandomDamage() {
        super(NAME);
    }


    @Override
    public void execute(Country against) {
    }
}
