package me.vehbi.countrybattles.shop.impl;

import me.vehbi.countrybattles.country.Country;
import me.vehbi.countrybattles.powerup.impl.RandomDamage;
import me.vehbi.countrybattles.shop.ShopItem;

public class RDamage extends ShopItem {
    public RDamage() {
        super("Random Damage", 100_000);
    }

    @Override
    protected void execute(Country country) {
        country.addPowerUp(new RandomDamage());
    }
}
