package FantasyAdventure;

/**
 * Magic weapon that casts spells (concrete product of the Factory pattern).
 *
 * @author Marcus Hauen-Limkilde
 * @version 1.0
 */
public class Staff implements Weapon {
    /**
     * Prints the spell-casting message.
     */
    @Override
    public void use() {
        System.out.println("Casting magic with a staff!");
    }
}