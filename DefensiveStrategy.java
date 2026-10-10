package FantasyAdventure;

/**
 * Battle strategy that holds a defensive position (Strategy pattern).
 *
 * @author Marcus Hauen-Limkilde
 * @version 1.0
 */
public class DefensiveStrategy implements BattleStrategy {
    /**
     * Prints the defensive stance message.
     */
    @Override
    public void execute(){
        System.out.println("Taking a defensive position.");
    }
}
