package FantasyAdventure;

/**
 * Component interface shared by heroes and their decorators (Decorator pattern).
 *
 * @author Marcus Hauen-Limkilde
 * @version 1.0
 */
public interface HeroComponent {
    /**
     * Displays information about the hero.
     */
    void showInfo();
    /**
     * Performs the hero's attack.
     */
    void attack();
}
