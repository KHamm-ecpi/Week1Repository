public class Hacker extends Character {

    public Hacker(String name, int power) {
        super(name, power);
    }

    @Override
    public String performAction() {
        return getName() + " uses Code Breaker to unlock a security door!";
    }
}