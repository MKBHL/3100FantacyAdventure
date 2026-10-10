package FantasyAdventure;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

/**
 * Receives and displays weather change notifications.
 *
 * @author Srinitya Doppalapudi
 * @version 1.0
 */

public class WeatherObserver implements PropertyChangeListener {

    private String heroName;

    public WeatherObserver(String heroName) {
        this.heroName = heroName;
    }

    @Override
    public void propertyChange(PropertyChangeEvent event) {
        System.out.println("Weather changed from " + event.getOldValue() + " to " + event.getNewValue());
    }
}
