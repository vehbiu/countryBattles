# Country Battles

A turn-based war strategy game built with **Java** and **JavaFX** for my **AP Computer Science A** class (Fall 2023). Pick one of 138 real-world countries, build up your military in the shop, and fight your way through every other nation on the map.

Every country starts with its real-world military budget and number of active-duty personnel, so picking a small country is a real challenge and picking a superpower is... less of one.

<p align="center">
  <img src="docs/demo.gif" alt="Country Battles gameplay demo" width="760">
</p>

## Screenshots

| Pick a country | Your country |
| --- | --- |
| ![Pick Country tab](docs/pick-country.png) | ![Your Country tab](docs/your-country.png) |
| **Shop** | **Fight** |
| ![Shop tab](docs/shop.png) | ![Current Fight tab](docs/current-fight.png) |

## About the project

This was a class project for AP CSA that puts the course's object-oriented concepts to use:

- **Inheritance and abstract classes**: `ShopItem` and `PowerUp` are abstract base classes, and each item/power-up (`Soldier`, `AtomicBomb`, `RandomDamage`, ...) extends them and overrides `execute()`
- **Enums**: `Strength` and `AttackMethod`, including logic inside the enum
- **ArrayLists and arrays** for countries, power-ups and shop items
- **File I/O** with JSON for loading country data and saving/loading games
- **A GUI** built in JavaFX with FXML

## Features

- **138 playable countries** loaded from JSON datasets of real military spending and active-duty troop counts
- **Strength tiers** (Very Weak → Very Strong) calculated from army size, which give a bonus in combat
- **Shop** to spend your budget on soldiers and power-ups
- **Turn-based fights** with three attack methods, each with its own risk/reward:
  | Method | Attack power |
  | --- | --- |
  | Ground / Soldier | Consistent (30–54%) |
  | Air / Fighter Jet | Medium spread (20–60%) |
  | Sea / Battleship | High variance (10–70%) |
- **Power-ups** you can use mid-fight, and enemy AI that gets random power-ups and uses them against you
- **Retreat** option (costs 25% of your army and cash)
- **Winner takes all**: beating a country adds its remaining budget and troops to yours, and you can't fight the same country twice
- **Save / load** your game state to JSON

## Shop

| Item | Price | Effect |
| --- | --- | --- |
| Soldier | $10,000 | +1 active-duty personnel |
| Delete Random PowerUp | $100,000 | Removes one of the enemy's power-ups |
| Random Damage | $15,000,000 | Destroys 13–40% of the enemy army and some of their cash (scaled by army size) |
| Atomic Bomb | $50,000,000,000 | Wipes out 55–99% of the enemy army (scaled by army size) |

## How to play

1. **Pick Country**: choose the country you'll play as (this can't be changed).
2. **Your Country**: check your budget, personnel and strength.
3. **Shop**: buy soldiers and power-ups.
4. **Fight**: pick a country to attack. The enemy gets 3 random power-ups to defend with.
5. **Current Fight**: choose an attack method and play rounds, use power-ups, or retreat. A side loses when its army drops to 500 or fewer.
6. **Options**: save your progress or load your last save.

## Running it

Requires **JDK 20+**. Maven is included through the wrapper.

```bash
git clone https://github.com/vehbiu/countryBattles.git
cd countryBattles
./mvnw clean javafx:run      # Windows: mvnw.cmd clean javafx:run
```

Run it from the project root, since save files are written to `src/main/resources/state.json`.

## Project structure

```
src/main/java/me/vehbi/countrybattles/
├── HelloApplication.java   # JavaFX entry point
├── HelloController.java    # UI logic for every tab
├── country/                # Country model, strength tiers, attack methods
├── shop/                   # Shop + purchasable items
├── powerup/                # Power-up effects used in fights
├── store/                  # In-memory country registry
└── util/                   # File I/O, dialogs, number formatting, save state
src/main/resources/me/vehbi/countrybattles/
├── hello-view.fxml         # UI layout
├── countries.json          # Military spending by country
└── countriesmil.json       # Active-duty personnel by country
```

## Built with

- Java 20
- JavaFX 20 (FXML)
- [org.json](https://github.com/stleary/JSON-java)
- Maven
