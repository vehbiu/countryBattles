package me.vehbi.countrybattles.shop;

import me.vehbi.countrybattles.shop.impl.Soldier;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class Shop {
    private static final ArrayList<ShopItem> items = new ArrayList<>() {{
        add(new Soldier());
    }};

    public static ArrayList<ShopItem> getItems() {
        return items;
    }

}
