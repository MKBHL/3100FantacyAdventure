package FantasyAdventure;

/**
 * Melee weapon that swings a sword (concrete product of the Factory pattern).
 *
 * @author Marcus Hauen-Limkilde
 * @version 1.0
 */
public class Sword implements Weapon { 
    /**
     * Prints the sword-swinging message.
     */
    @Override
    public void use() {
        System.out.println("Swinging a might sword!");
    }
}
