package me.vehbi.countrybattles;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.text.Text;
import me.vehbi.countrybattles.country.Country;
import me.vehbi.countrybattles.country.OwnedPowerUp;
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
    @FXML
    private ListView<OwnedPowerUp> currFightOtherTeamPowerups;
    @FXML
    private Text currFightOtherCountryData;
    @FXML
    private Text currFightCountryData;
    @FXML
    private ListView<OwnedPowerUp> currFightPowerups;
    @FXML
    private Text currFightFightInfo;
    @FXML
    private Tab currFightTab;
    @FXML
    private ListView<Country> fightableCountriesList;
    @FXML
    private Text armyBudget;
    @FXML
    private Text armyStrength;
    @FXML
    private ProgressIndicator armyStrengthProgress;
    @FXML
    private Text armyPersonnel;
    @FXML
    private TabPane tabPane;
    @FXML
    private ListView<Country> countryList;
    @FXML
    private TextField purchaseQty;
    @FXML
    private ListView<ShopItem> itemsList;
    private Country selectedCountry;
    private Country fightingAgainst;
    private final static String STATE_FILE = "src/main/resources/state.json";


    @FXML
    private void loadSavedState() {
        JSONObject data = FileUtil.readFileJson(STATE_FILE);
        String selectedCountry = data.getString("selected");
        JSONArray countries = data.getJSONArray("countries");
        countries.forEach(c -> {
            JSONObject country = (JSONObject) c;
            Country cCountry = Countries.getCountry(country.getString("name"));
            if (cCountry == null) return;
            cCountry.setArmySize(country.getInt("armySize"));
            cCountry.setBudget(country.getLong("budget"));
//            cCountry.setPowerUps(country.getJSONArray("powerups"));
        });
        this.selectedCountry = Countries.getCountry(selectedCountry);
//        tabPane.getTabs().forEach(tab -> tab.setDisable(false));
//        tabPane.getTabs().get(0).setDisable(true);
//        tabPane.getTabs().get(1).setText("Your country - " + selectedCountry);
//        tabPane.getSelectionModel().select(1);
//        tabPane.getTabs().forEach(tab -> tab.setDisable(false));
        if (tabPane.getTabs().get(0).getText().toLowerCase().contains("pick")) {
            tabPane.getTabs().remove(0);
            tabPane.getTabs().forEach(tab -> tab.setDisable(false));
        }
        currFightTab.setDisable(true);
        tabPane.getTabs().get(0).setText("Your country - " + selectedCountry);
        NotifUtil.showInfo("Loaded saved game!");
        display();
    }

    @FXML
    private void initialize() {
//        tabPane.getTabs().remove(tabPane.getTabs().size() - 1);
        System.out.println("[Init] Initializing");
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

        /* Load saved state */
        if (FileUtil.fileExists(STATE_FILE) && NotifUtil.showConfirm("Do you want to load your saved game?")) {
            loadSavedState();
            return;
        }

        System.out.println("[Init] Disabling tabs");
        tabPane.getTabs().forEach(tab -> tab.setDisable(true));
        tabPane.getTabs().get(0).setDisable(false);
        currFightTab.setDisable(true);

        display();
    }

    private void display() {
        if (selectedCountry == null) {
            countryList.getItems().addAll(Countries.getCountries());
            return;
        }
        if (fightingAgainst == null) {
            currFightTab.setDisable(true);
        }
        armyPersonnel.setText(NumberUtil.formatNumber(selectedCountry.getArmySize()));
        armyBudget.setText("$" + NumberUtil.formatNumber(selectedCountry.getBudget()));
        armyStrength.setText(selectedCountry.getStrength().getText());
        armyStrengthProgress.setProgress((selectedCountry.getStrength().ordinal() + 1D) / Strength.values().length);

        itemsList.getItems().clear();
        Shop.getItems().forEach(shopItem -> itemsList.getItems().add(shopItem));

        Countries.getCountries().forEach(country -> {
            if (!Objects.equals(country, selectedCountry)) fightableCountriesList.getItems().add(country);
        });

        if (fightingAgainst != null) {
            currFightFightInfo.setText(String.format(
                    "%s (You) vs. %s", selectedCountry.getName(), fightingAgainst.getName()
            ));
            currFightPowerups.getItems().clear();
            currFightPowerups.getItems().addAll(selectedCountry.getPowerUps());
            currFightOtherTeamPowerups.getItems().clear();
            currFightOtherTeamPowerups.getItems().addAll(fightingAgainst.getPowerUps());
            currFightCountryData.setText(selectedCountry.getGeneralInfo());
            currFightOtherCountryData.setText(fightingAgainst.getGeneralInfo());
        }
//        itemsList.getItems().clear();
//        Shop.getItems().forEach(shopItem -> itemsList.getItems().add(shopItem));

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
//        tabPane.getTabs().forEach(tab -> tab.setDisable(false));
//        tabPane.getTabs().get(0).setDisable(true);
//        tabPane.getTabs().get(1).setText("Your country - " + selected.getName().toString());
        tabPane.getTabs().remove(0);
//        System.out.println(tabPane.getTabs().get(0));
        tabPane.getTabs().forEach(tab -> tab.setDisable(false));
        tabPane.getTabs().get(0).setText("Your country - " + selected.getName());
//        tabPane.getTabs().get(0).getContent().setDisable(true);
        tabPane.getSelectionModel().select(0);
        display();

    }

    @FXML
    private void runSaveGameState() {
        GameState gameState = new GameState(selectedCountry, Countries.getCountries());
        FileUtil.writeFile(STATE_FILE, gameState.toJSON());
        System.out.println("OK wrote to file");
        NotifUtil.showSuccess("Saved Game State!");
    }

    @FXML
    private void runExecutePurchase() {
        ShopItem item = itemsList.getSelectionModel().getSelectedItem();
        if (item == null) {
            NotifUtil.showError("You have not selected an item!");
            return;
        }
        int qty;
        try {
            qty = Integer.parseInt(purchaseQty.getText());
        } catch (Exception e) {
            NotifUtil.showError("You have not entered a valid quantity!");
            return;
        }
        if (qty < 1) {
            NotifUtil.showError("You have not entered a valid quantity!");
            return;
        }
        if (selectedCountry.getBudget() < (item.getPrice() * qty)) {
            NotifUtil.showError("You do not have enough money to purchase this item!");
            return;
        }
        selectedCountry.setBudget(selectedCountry.getBudget() - (item.getPrice() * qty));
        for (int i = 0; i < qty; i++) {
            item.execute(selectedCountry);
        }
        NotifUtil.showInfo("You have purchased " + qty + "x " + item.getName() + "s!");
        display();
    }

    public void runStartFight() {
        fightingAgainst = fightableCountriesList.getSelectionModel().getSelectedItem();
        if (fightingAgainst == null) {
            NotifUtil.showError("You have not selected a country to fight against!");
            return;
        }
        if (!NotifUtil.showConfirm("Are you sure you want to fight against " + fightingAgainst.getName() + "?")) return;
        tabPane.getTabs().forEach(tab -> tab.setDisable(true));
        currFightTab.setDisable(false);
//        tabPane.getTabs().add(currFightTab);
        tabPane.getSelectionModel().select(currFightTab);
        display();
    }

}