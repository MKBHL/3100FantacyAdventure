package FantasyAdventure;

/**
 * Manages battles using different fighting strategies.
 *
 * @author Srinitya Doppalapudi
 * @version 1.0
 */

public class BattleController {
    
    private BattleStrategy strategy;

    public void setStrategy(BattleStrategy strategy) {
        this.strategy = strategy;
    }

    public void fight() {
        strategy.execute(); 
    }
}
