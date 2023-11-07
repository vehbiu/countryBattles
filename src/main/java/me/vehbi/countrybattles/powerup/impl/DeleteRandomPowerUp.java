package me.vehbi.countrybattles.powerup.impl;

import me.vehbi.countrybattles.country.Country;
import me.vehbi.countrybattles.powerup.PowerUp;

public class DeleteRandomPowerUp extends PowerUp {
    public final static String NAME = "Delete Random PowerUp";
    public DeleteRandomPowerUp() {
        super(NAME);
    }

    @Override
    public void execute(Country against) {

    }
}
