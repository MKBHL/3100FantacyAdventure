package FantasyAdventure;

/**
 * Battle strategy that charges directly at the enemy (Strategy pattern).
 *
 * @author Marcus Hauen-Limkilde
 * @version 1.0
 */
public class AggressiveStrategy implements BattleStrategy {
    /**
     * Prints the aggressive attack message.
     */
    @Override 
    public void execute() {
        System.out.println("Charging directly toward the enemy!");
    }
}
