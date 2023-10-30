package me.vehbi.countrybattles.powerup;

public abstract class PowerUp {
    private final String name;

    public final String getName() {
        return name;
    }

    public PowerUp(String name) {
        this.name = name;
    }
}
