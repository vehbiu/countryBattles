package me.vehbi.countrybattles.shop;

import me.vehbi.countrybattles.country.Country;

public abstract class ShopItem {
    private final String name;
    private final long price;


    public ShopItem(String name, long price) {
        this.name = name;
        this.price = price;
    }

    public long getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }

    public void buy(Country country) {
        if (country.getBudget() >= price) {
            country.setBudget(country.getBudget() - price);
            execute(country);
        }
    }

    protected abstract void execute(Country country);

    public String toString() {
        return String.format("%s - $%s", name, price);
    }
}
