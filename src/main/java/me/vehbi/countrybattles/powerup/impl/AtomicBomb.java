package me.vehbi.countrybattles.powerup.impl;

import me.vehbi.countrybattles.country.Country;
import me.vehbi.countrybattles.powerup.PowerUp;
import me.vehbi.countrybattles.util.NumberUtil;

public class AtomicBomb extends PowerUp {
    public final static String NAME = "Atomic Bomb";
    public AtomicBomb() {
        super(NAME);
    }

    @Override
    public void execute(Country against) {
        int size = against.getArmySize();
        against.setArmySize(NumberUtil.randomBetween((int)(size * 0.65), (int)(size * 0.85)));

    }
}
