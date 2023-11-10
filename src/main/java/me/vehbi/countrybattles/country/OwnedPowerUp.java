package me.vehbi.countrybattles.country;

import me.vehbi.countrybattles.powerup.PowerUp;
import org.json.JSONObject;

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
    public void rmvAmount(int amount) {
        this.amount -= amount;
    }
    public int getAmount() {
        return amount;
    }
    public JSONObject toJson() {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("name", powerUp.getName());
        jsonObject.put("amount", amount);
        return jsonObject;
    }
    public static OwnedPowerUp fromJson(JSONObject jsonObject) {
        return new OwnedPowerUp(PowerUp.getByName(jsonObject.getString("name")), jsonObject.getInt("amount"));
    }

    @Override
    public String toString() {
        return String.format("%sx %s", amount, powerUp.getName());
    }

}
