package me.vehbi.countrybattles.country;

public enum Strength {
    VERY_WEAK("Very Weak"), WEAK("Weak"), OKAY("Okay"), STRONG("Strong"), VERY_STRONG("Very Strong");
    private final String text;
    Strength(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public static Strength getStrength(int armySize) {
//        System.out.println("Checking army size of " + armySize);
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
