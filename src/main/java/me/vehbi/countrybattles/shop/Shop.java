package me.vehbi.countrybattles.shop;

import me.vehbi.countrybattles.shop.impl.RDamage;
import me.vehbi.countrybattles.shop.impl.Soldier;

import java.util.ArrayList;

public final class Shop {
    private static final ArrayList<ShopItem> items = new ArrayList<>() {{
        add(new Soldier());
        add(new RDamage());
    }};

    public static ArrayList<ShopItem> getItems() {
        return items;
    }

}
