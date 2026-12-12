
public class Mission {

    public static final int XP_REWARD = 50;
    private final String title;
    private final int requiredPower;
    private boolean completed;

    public Mission(String title) {
        this(title, 60);
    }

    public Mission(String title, int requiredPower) {
        this.title = title;
        this.requiredPower = requiredPower;
        completed = false;
    }

    public String getTitle() {
        return title;
    }

    public int getRequiredPower() {
        return requiredPower;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void completeMission() {
        completed = true;
    }

    // Resolve a mission using the selected adventurer's power.
    public void attemptMission(Character adventurer) {
        if (completed || adventurer.getHealth() == 0) {
            return;
        }

        if (adventurer.getPower() >= requiredPower) {
            adventurer.takeDamage(20);
            adventurer.gainExperience(XP_REWARD);
            completeMission();
        } else {
            adventurer.takeDamage(35);
        }
    }
}
