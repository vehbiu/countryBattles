package me.vehbi.countrybattles.powerup;

import me.vehbi.countrybattles.country.Country;
import me.vehbi.countrybattles.powerup.impl.AtomicBomb;
import me.vehbi.countrybattles.powerup.impl.RandomDamage;
import me.vehbi.countrybattles.powerup.impl.DeleteRandomPowerUp;

import java.util.List;

public abstract class PowerUp {
    public final String name;

    public final String getName() {
        return name;
    }

    public abstract void execute(Country against);

    public PowerUp(String name) {
        this.name = name;
    }
    public String toString() {
        return name;
    }

    public static PowerUp getByName(String name) {
        switch (name) {
            case RandomDamage.NAME -> {
                return new RandomDamage();
            }
            case DeleteRandomPowerUp.NAME -> {
                return new DeleteRandomPowerUp();
            }
            case AtomicBomb.NAME ->  {
                return new AtomicBomb();
            }

        }
        return null;
    }

}
