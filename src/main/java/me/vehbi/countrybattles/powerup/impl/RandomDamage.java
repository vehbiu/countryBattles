package me.vehbi.countrybattles.powerup.impl;

import me.vehbi.countrybattles.country.Country;
import me.vehbi.countrybattles.powerup.PowerUp;
import me.vehbi.countrybattles.util.NotifUtil;
import me.vehbi.countrybattles.util.NumberUtil;

import javax.swing.*;

public class RandomDamage extends PowerUp {
    public final static String NAME = "Random Damage";
    public RandomDamage() {
        super(NAME);
    }

    @Override
    public void execute(Country against) {
        int size = against.getArmySize();
        int lostSize;
        int lostCash;
        if (size < 100_000) {
            lostSize = NumberUtil.randomBetween((int)(size * 0.35), (int)(size * 0.40));
            lostCash = NumberUtil.randomBetween((int)(size * 0.25), (int)(size * 0.5));
        } else if (size < 1_000_000) {
            lostSize = NumberUtil.randomBetween((int)(size * 0.25), (int)(size * 0.29));
            lostCash = NumberUtil.randomBetween((int)(size * 0.15), (int)(size * 0.25));
        } else if (size < 10_000_000) {
            lostSize = NumberUtil.randomBetween((int)(size * 0.20), (int)(size * 0.24));
            lostCash = NumberUtil.randomBetween((int)(size * 0.05), (int)(size * 0.15));
        } else {
            lostSize = NumberUtil.randomBetween((int)(size * 0.13), (int)(size * 0.20));
            lostCash = NumberUtil.randomBetween((int)(size * 0.01), (int)(size * 0.05));
        }
        against.rmvArmySize(lostSize);
        against.rmvCash(lostCash);
        NotifUtil.showMsgDialog(against.getName() + " has lost " + NumberUtil.formatNumber(lostSize) + " soldiers and " + NumberUtil.formatNumber(lostCash) + " cash.", "Random Damage", JOptionPane.INFORMATION_MESSAGE);
    }
}
