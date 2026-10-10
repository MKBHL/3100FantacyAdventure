package FantasyAdventure;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

/**
 * Manages weather changes and notifies registered observers.
 *
 * @author Srinitya Doppalapudi
 * @version 1.0
 */

public class WeatherSystem {
    
    private String weather;
    private PropertyChangeSupport support;

    public WeatherSystem() {
         support = new PropertyChangeSupport(this);
    }

    public void addObserver(PropertyChangeListener listener) {
        support.addPropertyChangeListener(listener);
    }

    public void removeObserver(PropertyChangeListener listener) {
        support.removePropertyChangeListener(listener);
    }

    public void setWeather(String weather) {
        String oldWeather = this.weather;
        this.weather = weather;
        support.firePropertyChange("weather", oldWeather, weather);
    }
}
