package me.vehbi.countrybattles.country;

import me.vehbi.countrybattles.powerup.PowerUp;
import me.vehbi.countrybattles.util.NotifUtil;
import me.vehbi.countrybattles.util.NumberUtil;
import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

public final class Country {
    private final String name;
    private int armySize;
    private long budget;
    private final ArrayList<OwnedPowerUp> powerUps = new ArrayList<>();
    private final ArrayList<Country> foughtAgainst = new ArrayList<>();

    public Country(String name, long budget) {
        this.name = name;
        this.budget = budget;
    }

    public Country(String name, long budget, int armySize) {
        this.name = name;
        this.budget = budget;
        this.armySize = armySize;
    }

    //    public void attackRoundAgainst(Country against, AttackMethod attackMethod) {
//        int armySize = getArmySize();
//        double attackPower = AttackMethod.getAttackPower(attackMethod); // number between 0 and 1
//        if (getStrength().ordinal() > against.getStrength().ordinal()) {
//            attackPower += (attackPower + 0.2 <= 1.0) ? 0.2 : (1.0 - attackPower);
//        }
//        double againstAttackPower = 1.0 - attackPower;
//        System.out.println("Attack Power: " + attackPower);
//        System.out.println("Against Attack Power: " + againstAttackPower);
//        int attackAmount = (int) (against.getArmySize() * attackPower);
//        against.rmvArmySize(attackAmount);
//        int againstAttackAmount = (int) (armySize * againstAttackPower);
//        rmvArmySize(againstAttackAmount);
//    }
    public void attackRoundAgainst(Country against, AttackMethod attackMethod) {
        /* Other Country uses a powerup */
        ArrayList<OwnedPowerUp> otherPowerUps = against.getPowerUps();
        if (!otherPowerUps.isEmpty()) {
            OwnedPowerUp selected = otherPowerUps.get(NumberUtil.randomBetween(0, otherPowerUps.size() - 1));
            selected.getPowerUp().execute(this);
            NotifUtil.showMsgDialog(against.getName() + " used a " + selected.getPowerUp().getName() + " powerup against you.", "Powerup Used", javax.swing.JOptionPane.INFORMATION_MESSAGE);
            against.rmvPowerup(selected);
        }
        double attackPower = AttackMethod.getAttackPower(attackMethod); // number between 0 and 1
        if (getStrength().ordinal() > against.getStrength().ordinal()) {
            attackPower += (attackPower + 0.2 <= 1.0) ? 0.2 : (1.0 - attackPower);
        }

        int attackAmount = (int) (against.getArmySize() * attackPower);

        against.rmvArmySize(attackAmount);
        int weLose = attackAmount * NumberUtil.randomBetween(1, 17) / 10;
        rmvArmySize(weLose);

        System.out.println("We lost " + weLose + " soldiers.");
        System.out.println("They lost " + attackAmount + " soldiers.");

        NotifUtil.showMsgDialog(String.format("We lost %s soldiers.\nThey lost %s soldiers.", NumberUtil.withCommas(weLose), NumberUtil.withCommas(attackAmount)), "Attack Result", javax.swing.JOptionPane.INFORMATION_MESSAGE);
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

    public void rmvArmySize(int amount) {
        if (armySize - amount < 0) {
            this.armySize = 0;
            return;
        }
        this.armySize -= amount;
    }

    public long getBudget() {
        return budget;
    }

    public void setBudget(long l) {
        this.budget = l;
    }

    public void addBudget(long amt) {
        this.budget += amt;
    }

    public String getName() {
        return name;
    }

    public ArrayList<OwnedPowerUp> getPowerUps() {
        return powerUps;
    }

    public void rmvPowerup(OwnedPowerUp ownedPowerUp) {
        if (ownedPowerUp.getAmount() == 1) {
            powerUps.remove(ownedPowerUp);
            return;
        }
        ownedPowerUp.rmvAmount(1);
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

    public void addPowerUp(PowerUp powerUp) {
        addPowerUp(powerUp, 1);
    }

    public String getGeneralInfo() {
        return String.format("Name: %s\nArmy Size: %s\nBudget: $%s", name, NumberUtil.withCommas(armySize), NumberUtil.withCommas(budget));
    }

    public void setPowerUps(JSONArray powerups) {
        this.powerUps.clear();
        powerups.forEach(p -> this.powerUps.add(OwnedPowerUp.fromJson((JSONObject) p)));
    }

    public String toString() {
        return String.format("%s - $%s - %s personnel", name, NumberUtil.formatNumber(budget), NumberUtil.formatNumber(armySize));
    }

    public void rmvCash(int lostCash) {
        if (budget - lostCash < 0) {
            budget = 0;
            return;
        }
        budget -= lostCash;
    }

    public static Country fromJson(JSONObject jsonObject) {
        Country country = new Country(jsonObject.getString("name"), jsonObject.getLong("budget"), jsonObject.getInt("armySize"));
        country.setPowerUps(jsonObject.getJSONArray("powerups"));
        return country;
    }

    public JSONObject toJson() {
        return new JSONObject() {{
            put("name", name);
            put("budget", budget);
            put("armySize", armySize);
            put("powerups", getPowerUpsAsJson());
            put("foughtAgainst", new JSONArray() {{
                for (Country country : foughtAgainst) {
                    put(country.getName());
                }
            }});
        }};
    }

    //    public ArrayList<Country> getFoughtAgainst() {
//        return foughtAgainst;
//    }
    public boolean foughtAgainst(Country country) {
        return foughtAgainst.contains(country);
    }

    public void addFoughtAgainst(Country country) {
        foughtAgainst.add(country);
    }

//    public void setFoughtAgainst(ArrayList<Country> foughtAgainst) {
//        this.foughtAgainst.clear();
//        this.foughtAgainst.addAll(foughtAgainst);
//    }

    public void addArmySize(int armySize) {
        this.armySize += armySize;
    }
}
