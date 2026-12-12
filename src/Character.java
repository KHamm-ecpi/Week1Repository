
public class Character {

    private String name;
    private int power;
    private int health;
    private int experience;

    public Character(String name, int power) {
        this.name = name;
        setPower(power);
        health = 100;
        experience = 0;
    }

    public String getName() {
        return name;
    }

    public int getPower() {
        return power;
    }

    public int getHealth() {
        return health;
    }

    public int getExperience() {
        return experience;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPower(int power) {
        this.power = Math.max(1, power);
    }

    public void takeDamage(int damage) {
        if (damage > 0) {
            health = Math.max(0, health - damage);
        }
    }

    public void gainExperience(int amount) {
        if (amount > 0) {
            experience += amount;
        }
    }

    public void restoreHealth() {
        health = 100;
    }

    public String getSummary() {
        return "Character: " + name + " | Power: " + power
                + " | Health: " + health + "/100 | XP: " + experience;
    }

    public String performAction() {
        return name + " gets ready for an adventure.";
    }
}
