package me.vehbi.countrybattles.country;

public enum Strength {
    VERY_WEAK, WEAK, OKAY, STRONG, VERY_STRONG;

    public static Strength getStrength(int armySize) {
        if (armySize < 1000) {
            return VERY_WEAK;
        } else if (armySize < 10000) {
            return WEAK;
        } else if (armySize < 100000) {
            return OKAY;
        } else if (armySize < 1000000) {
            return STRONG;
        } else {
            return VERY_STRONG;
        }
    }
}
