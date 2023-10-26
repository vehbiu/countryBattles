package me.vehbi.countrybattles.country;

import me.vehbi.countrybattles.store.Countries;
import me.vehbi.countrybattles.util.NumberUtil;

public final class Country {
    private final String name;
//    private final Strength strength;
    private int armySize;
    private long budget;

    public Country(String name, long budget) {
        this.name = name;
        this.budget = budget;
        this.armySize = (int) (budget * 0.75 / 1000);
        this.budget -= armySize * 1000L;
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

    public long getBudget() {
        return budget;
    }
}
