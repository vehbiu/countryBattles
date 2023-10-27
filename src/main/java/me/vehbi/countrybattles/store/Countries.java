package me.vehbi.countrybattles.store;

import me.vehbi.countrybattles.country.Country;

import java.util.ArrayList;

public final class Countries {
    private final static ArrayList<Country> countries = new ArrayList<>();
    public static ArrayList<Country> getCountries() {
        return countries;
    }
    public static void addCountry(Country country) {
        countries.add(country);
    }
    public static Country getCountry(String name) {
        for (Country country : countries) {
            if (country.getName().equals(name)) {
                return country;
            }
        }
        return null;
    }
}
