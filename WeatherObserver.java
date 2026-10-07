package FantasyAdventure;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

public class WeatherObserver implements PropertyChangeListener {

    private String heroName;

    public WeatherObserver(String heroName) {
        this.heroName = heroName;
    }

    @Override
    public void propertyChange(PropertyChangeEvent event) {
        // TODO: 
        // Print how this hero reacts
        // to the new weather
    }
}
