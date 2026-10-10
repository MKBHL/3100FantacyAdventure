package FantasyAdventure;

public class AggressiveStrategy implements BattleStrategy {
    @Override 
    public void execute() {
        System.out.println("Charging directly toward the enemy!");
    }
}
