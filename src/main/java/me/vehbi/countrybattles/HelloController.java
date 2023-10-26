package me.vehbi.countrybattles;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.control.TabPane;
import javafx.scene.layout.AnchorPane;
import javafx.scene.text.Text;
import me.vehbi.countrybattles.country.Country;
import me.vehbi.countrybattles.country.Strength;
import me.vehbi.countrybattles.store.Countries;
import me.vehbi.countrybattles.util.FileUtil;
import me.vehbi.countrybattles.util.NotifUtil;
import me.vehbi.countrybattles.util.NumberUtil;
import org.json.JSONArray;
import org.json.JSONObject;

import java.util.Objects;

public class HelloController {
    public Text armyBudget;
    public Text armyStrength;
    public ProgressIndicator armyStrengthProgress;
    @FXML
    private Text armyPersonnel;
    @FXML
    private TabPane tabPane;
    private double x, y = 0;
    public AnchorPane dragBar;
    private Country selectedCountry;

    @FXML
    private ListView<Country> countryList;
    @FXML
    private Label welcomeText;

    @FXML
    private void initialize() {
        dragBar.setOnMousePressed(mouseEvent -> {
            x = mouseEvent.getX();
            y = mouseEvent.getY();
        });

        dragBar.setOnMouseDragged(mouseEvent -> {
            HelloApplication.stage.setX(mouseEvent.getScreenX() - x);
            HelloApplication.stage.setY(mouseEvent.getScreenY() - y);
        });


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
        display();
    }

    private void display() {
        if (selectedCountry == null) {
            countryList.getItems().addAll(Countries.getCountries());
            return;
        }
        armyPersonnel.setText(NumberUtil.formatNumber(selectedCountry.getArmySize()));
        armyBudget.setText("$" + NumberUtil.formatNumber(selectedCountry.getBudget()));
        armyStrength.setText(selectedCountry.getStrength().getText());
        armyStrengthProgress.setProgress((double) selectedCountry.getStrength().ordinal() / Strength.values().length - 1);
    }

    @FXML
    private void runPickCountry() {
        Country selected = countryList.getSelectionModel().getSelectedItem();
        if (selected == null) {
            NotifUtil.showError("You have not selected a Country!");
            return;
        }
        this.selectedCountry = selected;
        tabPane.getTabs().get(0).setDisable(true);
        tabPane.getTabs().get(0).getContent().setDisable(true);
        tabPane.getSelectionModel().select(1);
        display();

    }
}

