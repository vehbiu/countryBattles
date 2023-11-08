package me.vehbi.countrybattles.shop;

import me.vehbi.countrybattles.shop.impl.ABomb;
import me.vehbi.countrybattles.shop.impl.DelRandPowerUp;
import me.vehbi.countrybattles.shop.impl.RDamage;
import me.vehbi.countrybattles.shop.impl.Soldier;

import java.util.ArrayList;

public final class Shop {
    public static final ShopItem[] items = new ShopItem[] {
            new Soldier(), new RDamage(), new DelRandPowerUp(), new ABomb()
    };
//    private static final ArrayList<ShopItem> items = new ArrayList<>() {{
//        add(new Soldier());
//        add(new RDamage());
//        add(new DelRandPowerUp())
//    }};

//    public static ArrayList<ShopItem> getItems() {
//        return items;
//    }

}
