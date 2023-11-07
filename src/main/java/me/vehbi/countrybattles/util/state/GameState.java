package me.vehbi.countrybattles.util.state;

import me.vehbi.countrybattles.country.Country;
import org.json.JSONObject;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class GameState {
    private final Country selectedCountry;
    private final ArrayList<Country> countries;

    public GameState(Country selectedCountry, ArrayList<Country> countries) {
        this.selectedCountry = selectedCountry;
        this.countries = countries;
    }

    public JSONObject toJSON() {
        ArrayList<JSONObject> c = new ArrayList<>();
        for (Country country : countries) {
            c.add(new JSONObject() {{
                put("name", country.getName());
                put("armySize", country.getArmySize());
                put("budget", country.getBudget());
                put("powerups", country.getPowerUpsAsJson());
            }});
        }
        return new JSONObject() {{
            put("selected", selectedCountry.getName());
            put("countries", c);
        }};
//        return new JSONObject() {{
//            put("selected", selectedCountry.getName());
//            put("countries", countries.stream().map(country -> {
//                return new JSONObject() {{
//                    put("name", country.getName());
//                    put("armySize", country.getArmySize());
//                    put("budget", country.getBudget());
//                    put("powerups", country.getPowerUps());
//                }};
//            }));
//        }};

    }
}
