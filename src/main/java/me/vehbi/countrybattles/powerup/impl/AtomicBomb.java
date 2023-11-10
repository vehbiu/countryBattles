package me.vehbi.countrybattles.powerup.impl;

import me.vehbi.countrybattles.country.Country;
import me.vehbi.countrybattles.powerup.PowerUp;
import me.vehbi.countrybattles.util.NotifUtil;
import me.vehbi.countrybattles.util.NumberUtil;

import javax.swing.*;

public class AtomicBomb extends PowerUp {
    public final static String NAME = "Atomic Bomb";
    public AtomicBomb() {
        super(NAME);
    }

    @Override
    public void execute(Country against) {
        int size = against.getArmySize();
//        int lost = NumberUtil.randomBetween((int)(size * 0.65), (int)(size * 0.85));
        int lost;
        if (size < 100_000) {
            lost = NumberUtil.randomBetween((int)(size * 0.85), (int)(size * 0.99));
        } else if (size < 1_000_000) {
            lost = NumberUtil.randomBetween((int)(size * 0.75), (int)(size * 0.85));
        } else if (size < 10_000_000) {
            lost = NumberUtil.randomBetween((int)(size * 0.65), (int)(size * 0.75));
        } else {
            lost = NumberUtil.randomBetween((int)(size * 0.55), (int)(size * 0.65));
        }
        against.rmvArmySize(lost);
        NotifUtil.showMsgDialog(against.getName() + " has lost " + NumberUtil.formatNumber(lost) + " soldiers.", "Atomic Bomb", JOptionPane.INFORMATION_MESSAGE);
    }
}
