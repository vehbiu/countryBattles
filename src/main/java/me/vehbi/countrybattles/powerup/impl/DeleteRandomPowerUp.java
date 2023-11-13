package me.vehbi.countrybattles.powerup.impl;

import me.vehbi.countrybattles.country.Country;
import me.vehbi.countrybattles.country.OwnedPowerUp;
import me.vehbi.countrybattles.powerup.PowerUp;
import me.vehbi.countrybattles.util.ArrayUtil;
import me.vehbi.countrybattles.util.NotifUtil;

import java.util.ArrayList;

public class DeleteRandomPowerUp extends PowerUp {
    public final static String NAME = "Delete Random PowerUp";
    public DeleteRandomPowerUp() {
        super(NAME);
    }

    @Override
    public void execute(Country against) {
        ArrayList<OwnedPowerUp> powerups = against.getPowerUps();
        OwnedPowerUp selected = ArrayUtil.getRandom(powerups);
        if (selected == null) return;
        powerups.remove(selected);
        if (selected.getAmount() == 1) powerups.remove(selected);
        else selected.rmvAmount(1);
//        NotifUtil.showMsgDialog(against.getName() + " has lost a " + selected.getPowerUp().getName() + " powerup.", "Delete Random PowerUp", 0);
    }
}
