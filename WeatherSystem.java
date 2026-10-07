package FantasyAdventure;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

public class WeatherSystem {
    
    private String weather;
    private PropertyChangeSupport support;

    public WeatherSystem() {
        // TODO: 
    }

    public void addObserver(PropertyChangeListener listener) {
        // TODO:
    }

    public void removeObserver(PropertyChangeListener listener) {
        // TODO:
    }

    public void setWeather(String weather) {
        // TODO: 
        // Store old weather
        // Change the weather
        // nofidy observer
    }
}
