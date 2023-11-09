package me.vehbi.countrybattles.shop.impl;

import me.vehbi.countrybattles.country.Country;
import me.vehbi.countrybattles.powerup.impl.AtomicBomb;
import me.vehbi.countrybattles.shop.ShopItem;

public class ABomb extends ShopItem {
    public ABomb() {
        super("Atomic Bomb", 50_000_000_000L);
    }

    @Override
    public void execute(Country country) {
        country.addPowerUp(new AtomicBomb());
    }
}
