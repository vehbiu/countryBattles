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
        int lost = NumberUtil.randomBetween((int)(size * 0.65), (int)(size * 0.85));
        against.setArmySize(lost);
        NotifUtil.showMsgDialog(against.getName() + " has lost " + NumberUtil.formatNumber(lost) + " soldiers.", "Atomic Bomb", JOptionPane.INFORMATION_MESSAGE);
    }
}
