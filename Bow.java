package FantasyAdventure;

/**
 * Ranged weapon that shoots arrows (concrete product of the Factory pattern).
 *
 * @author Marcus Hauen-Limkilde
 * @version 1.0
 */
public class Bow implements Weapon {
    
    /**
     * Prints the bow-firing message.
     */
    @Override
    public void use() {
        System.out.println("Shooting an arrow!");
    }
}
