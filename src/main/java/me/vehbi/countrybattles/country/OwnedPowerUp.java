package me.vehbi.countrybattles.country;

import me.vehbi.countrybattles.powerup.PowerUp;

public class OwnedPowerUp {
    private final PowerUp powerUp;
    private int amount;

    public OwnedPowerUp(PowerUp powerUp, int amount) {
        this.powerUp = powerUp;
        this.amount = amount;
    }

    public PowerUp getPowerUp() {
        return powerUp;
    }

    public void addAmount(int amount) {
        this.amount += amount;
    }

    @Override
    public String toString() {
        return String.format("%sx %s", amount, powerUp.getName());
    }
}
