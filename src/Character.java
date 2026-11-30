/**
 * Base class for all adventurers in Stickman Adventures.
 * Warrior, Hacker, and Explorer inherit from this class.
 */
public class Character {

    private String name;
    private int power;

    public Character(String name, int power) {
        this.name = name;
        this.power = power;
    }

    public String getName() {
        return name;
    }

    public int getPower() {
        return power;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPower(int power) {
        this.power = power;
    }

    public String getSummary() {
        return "Character: " + name + " | Power: " + power;
    }

    // Subclasses override this with their own special ability.
    public String performAction() {
        return name + " gets ready for an adventure.";
    }
}