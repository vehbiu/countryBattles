package me.vehbi.countrybattles.shop.impl;

import me.vehbi.countrybattles.country.Country;
import me.vehbi.countrybattles.powerup.impl.DeleteRandomPowerUp;
import me.vehbi.countrybattles.shop.ShopItem;

public class DelRandPowerUp extends ShopItem {

    public DelRandPowerUp() {
        super("Delete random PowerUp from other country", 100_000);
    }

    @Override
    public void execute(Country country) {
         country.addPowerUp(new DeleteRandomPowerUp());
    }
}
