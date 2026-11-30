public class Warrior extends Character {

    public Warrior(String name, int power) {
        super(name, power);
    }

    @Override
    public String performAction() {
        return getName() + " uses Sword Strike to battle a dungeon monster!";
    }
}