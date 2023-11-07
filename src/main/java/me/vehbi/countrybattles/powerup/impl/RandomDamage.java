package me.vehbi.countrybattles.powerup.impl;

import me.vehbi.countrybattles.country.Country;
import me.vehbi.countrybattles.country.OwnedPowerUp;
import me.vehbi.countrybattles.powerup.PowerUp;
import me.vehbi.countrybattles.util.ArrayUtil;

public class RandomDamage extends PowerUp {
    public final static String NAME = "Random Damage";
    private final static int AMOUNT = 1;
    public RandomDamage() {
        super(NAME);
    }


    @Override
    public void execute(Country against) {
        OwnedPowerUp owned = ArrayUtil.random(against.getPowerUps());
        if (owned.getAmount() <= AMOUNT) {
            against.rmvPowerUp(owned);
            return;
        }
        owned.rmvAmount(AMOUNT);
    }
}
