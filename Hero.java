package FantasyAdventure;

/**
 * Represents a hero with a weapon and attack ability.
 *
 * @author Srinitya Doppalapudi
 * @version 1.0
 */

public class Hero implements HeroComponent {
    
    private String name;
    private String heroClass;
    private int level;
    private Weapon weapon;

    public Hero(String name, String heroClass, int level, Weapon weapon) {
        this.name = name;
        this.heroClass = heroClass;
        this.level = level;
        this.weapon = weapon;
    }

    @Override
    public void showInfo() {
        System.out.println("Name: " + name
            + ", Class: " + heroClass
            + ", Level: " + level
            + ", Weapon: " + weapon.getClass().getSimpleName());
    }

    @Override
    public void attack() {
         weapon.use();
    }
} 
