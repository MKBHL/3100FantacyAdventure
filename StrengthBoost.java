package FantasyAdventure;

/**
 * Adds a strength boost to a hero's attack using the Decorator pattern.
 *
 * @author Srinitya Doppalapudi
 * @version 1.0
 */

public class StrengthBoost extends HeroDecorator {

    public StrengthBoost(HeroComponent hero) {
        super(hero);
    }

    @Override
    public void attack() {
        super.attack();
        System.out.println("Strength Boost activated!");
    }
}

