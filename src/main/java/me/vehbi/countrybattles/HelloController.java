package me.vehbi.countrybattles;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import me.vehbi.countrybattles.country.Country;
import me.vehbi.countrybattles.store.Countries;
import me.vehbi.countrybattles.util.FileUtil;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.math.BigDecimal;
import java.util.Objects;

public class HelloController {
    @FXML
    private Label welcomeText;

    @FXML
    private void initialize() {
        System.out.println("[Init] Getting country data");
        JSONArray data = (JSONArray) FileUtil.readFileJson(Objects.requireNonNull(getClass().getResource("countries.json")).getFile()).get("data");
        System.out.println("[Init] Adding countries");
        data.forEach(item -> {
            JSONObject yea = (JSONObject) item;
            Countries.getCountries().add(new Country(
                    yea.getString("country"),
                    yea.getLong("militarySpendingByCountry_spending")
            ));
        });
        System.out.println("[Init] Added " + Countries.getCountries().size() + " countries.");

    }

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}