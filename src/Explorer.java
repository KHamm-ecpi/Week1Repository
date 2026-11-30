public class Explorer extends Character {

    public Explorer(String name, int power) {
        super(name, power);
    }

    @Override
    public String performAction() {
        return getName() + " uses Star Scanner to discover a new planet!";
    }
}