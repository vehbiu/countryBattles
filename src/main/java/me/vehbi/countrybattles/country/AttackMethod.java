package me.vehbi.countrybattles.country;

import me.vehbi.countrybattles.util.NumberUtil;

public enum AttackMethod {
    GROUND("Ground / Soldier"), AIR("Air / Fighter Jet"), SEA("Sea / Battleship");

    private final String name;

    AttackMethod(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
    public String toString() {
        return name;
    }

    public static final double MAX_ATTACK_POWER = 500;
    public static double getAttackPower(AttackMethod attackMethod) {
        return switch (attackMethod) {
            case GROUND -> (double) NumberUtil.randomBetween(150, 270) / MAX_ATTACK_POWER;
            case AIR -> (double) NumberUtil.randomBetween(100, 300) / MAX_ATTACK_POWER;
            case SEA -> (double) NumberUtil.randomBetween(50, 350) / MAX_ATTACK_POWER;
        };
    }
}
