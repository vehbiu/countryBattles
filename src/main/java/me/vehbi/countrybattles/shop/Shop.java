package me.vehbi.countrybattles.shop;

import me.vehbi.countrybattles.powerup.PowerUp;
import me.vehbi.countrybattles.shop.impl.ABomb;
import me.vehbi.countrybattles.shop.impl.DelRandPowerUp;
import me.vehbi.countrybattles.shop.impl.RDamage;
import me.vehbi.countrybattles.shop.impl.Soldier;

import java.util.ArrayList;

public final class Shop {
    public static final ShopItem[] items = new ShopItem[] {
            new Soldier(), new RDamage(), new DelRandPowerUp(), new ABomb()
    };

    public static ShopItem getRandomShopItem() {
        // really low change of ABomb but high of everything else
        if (Math.random() < 0.05) return items[3];
        return items[(int) (Math.random() * (items.length - 1))];
    }
//    private static final ArrayList<ShopItem> items = new ArrayList<>() {{
//        add(new Soldier());
//        add(new RDamage());
//        add(new DelRandPowerUp())
//    }};

//    public static ArrayList<ShopItem> getItems() {
//        return items;
//    }

}
