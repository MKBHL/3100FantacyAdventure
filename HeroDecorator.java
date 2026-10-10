package FantasyAdventure;

/**
 * Abstract base decorator that wraps a {@link HeroComponent} and forwards calls to it (Decorator pattern).
 *
 * @author Marcus Hauen-Limkilde
 * @version 1.0
 */
public abstract class HeroDecorator implements HeroComponent {
    
    /** The wrapped hero component. */
    protected HeroComponent hero;

    /**
     * Creates a decorator around the given hero.
     *
     * @param hero the hero component to wrap
     */
    public HeroDecorator(HeroComponent hero) {
        this.hero = hero;
    }

    /**
     * Delegates to the wrapped hero's info display.
     */
    @Override
    public void showInfo() {
        hero.showInfo();
    }

    /**
     * Delegates to the wrapped hero's attack.
     */
    @Override
    public void attack() {
        hero.attack();
    }
}

