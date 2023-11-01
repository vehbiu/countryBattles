package me.vehbi.countrybattles.shop.impl;

import me.vehbi.countrybattles.country.Country;
import me.vehbi.countrybattles.shop.ShopItem;

public class Soldier extends ShopItem {
    public Soldier() {
        super("Soldier", 10_000);
    }

    @Override
    public void execute(Country country) {
        country.setArmySize(country.getArmySize() + 1);
//        System.out.println("Soldier added to " + country.getName() + "!");
    }
}
