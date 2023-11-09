package me.vehbi.countrybattles.country;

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
}
