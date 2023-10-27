package me.vehbi.countrybattles.shop.impl;

import me.vehbi.countrybattles.country.Country;
import me.vehbi.countrybattles.shop.ShopItem;

public class Soldier extends ShopItem {
    public Soldier() {
        super("1x Soldier", 10_000);
    }

    @Override
    protected void execute(Country country) {
        country.setArmySize(country.getArmySize() + 1);
    }
}
