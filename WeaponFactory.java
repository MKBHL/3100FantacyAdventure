package FantasyAdventure;

/**
 * Creates different types of weapons using the Factory design pattern.
 *
 * @author Srinitya Doppalapudi
 * @version 1.0
 */

public class WeaponFactory {
    
    public static Weapon createWeapon(String type) {
        if (type.equalsIgnoreCase("Sword")) {
            return new Sword();
        } else if (type.equalsIgnoreCase("Bow")) {
            return new Bow();
        } else if (type.equalsIgnoreCase("Staff")) {
            return new Staff();
        }

        return null;
    }
}

