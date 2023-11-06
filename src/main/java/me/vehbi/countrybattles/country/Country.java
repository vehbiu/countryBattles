package me.vehbi.countrybattles.country;

import me.vehbi.countrybattles.powerup.PowerUp;
import me.vehbi.countrybattles.util.NumberUtil;
import org.json.JSONArray;

import java.util.ArrayList;

public final class Country {
    private final String name;
    private int armySize;
    private long budget;
//    private final ArrayList<PowerUp> powerUps = new ArrayList<>();
    private final ArrayList<OwnedPowerUp> powerUps = new ArrayList<>();

    public Country(String name, long budget) {
        this.name = name;
        this.budget = budget;
//        this.armySize = (int) (budget * 0.75 / 10_000);
//        this.budget -= armySize * 10_000L;
//        this.strength = Strength.getStrength(armySize);
    }

    public Country(String name, long budget, int armySize) {
        this.name = name;
        this.budget = budget;
        this.armySize = armySize;
//        this.strength = Strength.getStrength(armySize);
    }

    public boolean willWinAgainst(Country other) {
        return true;
//        if ((strength > other.getStrength()) && (strength.ordinal() > other.getStrength().ordinal() + 1)) {
//            return true;
//        } else if ((strength < other.getStrength()) && (strength.ordinal() < other.getStrength().ordinal() - 1)) {
//            return false;
//        }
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

    public Object getName() {
        return name;
    }

    public void setBudget(long l) {
        this.budget = l;
    }

//    public ArrayList<PowerUp> getPowerUps() {
//        return powerUps;
//    }
    public ArrayList<OwnedPowerUp> getPowerUps() {
        return powerUps;
    }

//    public void addPowerUp(PowerUp powerUp) {
//        powerUps.add(powerUp);
//    }

    public void addPowerUp(PowerUp powerUp, int amount) {
        for (OwnedPowerUp ownedPowerUp : powerUps) {
            if (ownedPowerUp.getPowerUp().getName().equals(powerUp.getName())) {
                ownedPowerUp.addAmount(amount);
                return;
            }
        }
        powerUps.add(new OwnedPowerUp(powerUp, amount));
    }

    public void addPowerUp(PowerUp powerUp) {
        addPowerUp(powerUp, 1);
    }

    public String getGeneralInfo() {
        return String.format("Name: %s\nArmy Size: %s\nBudget: %s", name, NumberUtil.withCommas(armySize), NumberUtil.withCommas(budget));
    }


}
