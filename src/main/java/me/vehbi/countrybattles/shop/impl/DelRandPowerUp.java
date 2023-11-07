package me.vehbi.countrybattles.shop.impl;

import me.vehbi.countrybattles.country.Country;
import me.vehbi.countrybattles.shop.ShopItem;

public class DelRandPowerUp extends ShopItem {
    public DelRandPowerUp(String name, long price) {
        super("Delete random PowerUp from other team", 15000);
    }

    public void execute(Country country) {

    }
}
