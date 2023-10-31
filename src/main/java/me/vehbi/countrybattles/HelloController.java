package me.vehbi.countrybattles;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.text.Text;
import me.vehbi.countrybattles.country.Country;
import me.vehbi.countrybattles.country.Strength;
import me.vehbi.countrybattles.shop.Shop;
import me.vehbi.countrybattles.shop.ShopItem;
import me.vehbi.countrybattles.store.Countries;
import me.vehbi.countrybattles.util.FileUtil;
import me.vehbi.countrybattles.util.NotifUtil;
import me.vehbi.countrybattles.util.NumberUtil;
import me.vehbi.countrybattles.util.state.GameState;
import org.json.JSONArray;
import org.json.JSONObject;

import java.util.Objects;

public class HelloController {
    public TextField purchaseQty;
    public ListView<ShopItem> itemsList;
//    private String name;
    public Text armyBudget;
    public Text armyStrength;
    public ProgressIndicator armyStrengthProgress;
    @FXML
    private Text armyPersonnel;
    @FXML
    private TabPane tabPane;
    public AnchorPane dragBar;
    private Country selectedCountry;

    @FXML
    private ListView<Country> countryList;
    private final static String STATE_FILE = "src/resources/state.json";


    private void loadSavedState() {

    }
    private void saveGameState() {

    }

    @FXML
    private void initialize() {
        if (FileUtil.fileExists(STATE_FILE) && NotifUtil.showConfirm("Do you want to load your saved game?")) {
            loadSavedState();
            return;
        }

        System.out.println("[Init] Initializing");

        System.out.println("[Init] Disabling tabs");
        tabPane.getTabs().forEach(tab -> tab.setDisable(true));
        tabPane.getTabs().get(0).setDisable(false);



        System.out.println("[Init] Getting country data");
        JSONArray data = FileUtil.readAsJSONArray(Objects.requireNonNull(getClass().getResource("countries.json")).getFile());
        System.out.println("[Init] Adding countries");
        data.forEach(item -> {
            JSONObject yea = (JSONObject) item;
            Countries.addCountry(new Country(
                    yea.getString("country"),
                    yea.getLong("militarySpendingByCountry_spending")
            ));
        });
        System.out.println("[Init] Getting military data");
        JSONArray mil = FileUtil.readAsJSONArray(Objects.requireNonNull(getClass().getResource("countriesmil.json")).getFile());
        System.out.println("[Init] Adding military data");
        mil.forEach(item -> {
            JSONObject yea = (JSONObject) item;
            Country country = Countries.getCountry(yea.getString("country"));
            if (country == null) return;
            if (!(yea.get("militarySizeByCountry_activeDuty") instanceof Integer)) return;

            country.setArmySize(yea.getInt("militarySizeByCountry_activeDuty"));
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
        armyStrengthProgress.setProgress((selectedCountry.getStrength().ordinal() + 1D) / Strength.values().length);

        Shop.getItems().forEach(shopItem -> itemsList.getItems().add(shopItem));
        
        
    }

    @FXML
    private void runPickCountry() {
        Country selected = countryList.getSelectionModel().getSelectedItem();
        if (selected == null) {
            NotifUtil.showError("You have not selected a Country! test");
            return;
        }
        if (!NotifUtil.showConfirm("Are you sure you want to pick " + selected.getName().toString() + "?")) return;
        this.selectedCountry = selected;
        tabPane.getTabs().forEach(tab -> tab.setDisable(false));
        tabPane.getTabs().get(0).setDisable(true);
        tabPane.getTabs().get(1).setText("Your country - " + selected.getName().toString());
//        tabPane.getTabs().get(0).getContent().setDisable(true);
        tabPane.getSelectionModel().select(1);
        display();

    }

    public void runSaveGameState(MouseEvent mouseEvent) {
        GameState gameState = new GameState(selectedCountry, Countries.getCountries());
        System.out.println(gameState.toJSON().toString());

    }
}

