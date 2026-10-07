package FantasyAdventure;

public abstract class HeroDecorator implements HeroComponent {
    
    protected HeroComponent;

    public HeroDecorator(HeroComponent hero) {
        this.hero = hero;
    }

    @Override
    public void showInfo() {
        hero.showInfo();
    }

    @Override
    public void attack() {
        hero.attack();
    }
}

