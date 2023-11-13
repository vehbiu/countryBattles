package me.vehbi.countrybattles.shop.impl;

import me.vehbi.countrybattles.country.Country;
import me.vehbi.countrybattles.powerup.impl.RandomDamage;
import me.vehbi.countrybattles.shop.ShopItem;

import java.util.Random;

public class RDamage extends ShopItem {
    public RDamage() {
        super("Random Damage", 150_00_000);
    }
    @Override
    public void execute(Country country) {
        country.addPowerUp(new RandomDamage());
    }
}
