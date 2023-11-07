package me.vehbi.countrybattles.country;

import me.vehbi.countrybattles.powerup.PowerUp;
import me.vehbi.countrybattles.util.NumberUtil;
import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

public final class Country {
    private final String name;
    private int armySize;
    private long budget;
    private final ArrayList<OwnedPowerUp> powerUps = new ArrayList<>();

    public Country(String name, long budget) {
        this.name = name;
        this.budget = budget;
    }

    public Country(String name, long budget, int armySize) {
        this.name = name;
        this.budget = budget;
        this.armySize = armySize;
    }

    public boolean willWinAgainst(Country other) {
        return true;
    }

    public String toString() {
        return String.format("%s - $%s - %s personnel", name, NumberUtil.formatNumber(budget), NumberUtil.formatNumber(armySize));
    }

    public Strength getStrength() {
        return Strength.getStrength(armySize);
    }

    public int getArmySize() {
        return armySize;
    }

    public void setArmySize(int armySize) {
        this.armySize = armySize;
    }

    public long getBudget() {
        return budget;
    }

    public String getName() {
        return name;
    }

    public void setBudget(long l) {
        this.budget = l;
    }

    public ArrayList<OwnedPowerUp> getPowerUps() {
        return powerUps;
    }

    public JSONArray getPowerUpsAsJson() {
        JSONArray powerUps = new JSONArray();
        for (OwnedPowerUp ownedPowerUp : this.powerUps) {
            powerUps.put(ownedPowerUp.toJson());
        }
        return powerUps;
    }
    public void addPowerUp(PowerUp powerUp, int amount) {
        for (OwnedPowerUp ownedPowerUp : powerUps) {
            if (ownedPowerUp.getPowerUp().getName().equals(powerUp.getName())) {
                ownedPowerUp.addAmount(amount);
                return;
            }
        }
        powerUps.add(new OwnedPowerUp(powerUp, amount));
    }

    public void rmvPowerUp(OwnedPowerUp powerUp) {
        this.powerUps.remove(powerUp);
    }

    public void addPowerUp(PowerUp powerUp) {
        addPowerUp(powerUp, 1);
    }

    public String getGeneralInfo() {
        return String.format("Name: %s\nArmy Size: %s\nBudget: %s", name, NumberUtil.withCommas(armySize), NumberUtil.withCommas(budget));
    }

    public void setPowerUps(JSONArray powerups) {
        this.powerUps.clear();
        powerups.forEach(p -> {
            this.powerUps.add(OwnedPowerUp.fromJson((JSONObject) p));
        });
    }
}
