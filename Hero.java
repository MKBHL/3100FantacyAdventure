package FantasyAdventure;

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
            + ", Weapon: " + weapon);
    }

    @Override
    public void attack() {
        // TODO: USe the Hero's weapon
    }
} 
