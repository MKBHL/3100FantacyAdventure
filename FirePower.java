package FantasyAdventure;

/**
 * Adds fire power to a hero's attack using the Decorator pattern.
 *
 * @author Srinitya Doppalapudi
 * @version 1.0
 */

public class FirePower extends HeroDecorator {

    public FirePower(HeroComponent hero) {
        super(hero);
    }

    @Override
    public void attack() {
        super.attack();
        System.out.println("Fire Power activated!");
    }
}