package FantasyAdventure;

/**
 * Runs the fantasy adventure and demonstrates all five design patterns.
 *
 * @author Srinitya Doppalapudi
 * @version 1.0
 */

public class Main {

    public static void main(String[] args) {
        Weapon weapon = WeaponFactory.createWeapon("bow");

        Hero hero = new HeroBuilder()
                .setName("Aria")
                .setHeroClass("Ranger")
                .setLevel(5)
                .setWeapon(weapon)
                .build();

        hero.showInfo();
        hero.attack();

        HeroComponent poweredHero = new FirePower(new StrengthBoost(hero));

        poweredHero.attack();

        BattleController battle = new BattleController();
        battle.setStrategy(new AggressiveStrategy());
        battle.fight();
        battle.setStrategy(new DefensiveStrategy());
        battle.fight();

        WeatherSystem weather = new WeatherSystem();
        WeatherObserver observer = new WeatherObserver("Aria");
        weather.addObserver(observer);
        weather.setWeather("Stormy");
        weather.setWeather("Sunny");


    }

}
