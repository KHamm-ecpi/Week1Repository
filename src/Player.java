
public class Player {

    private String name;
    private int level;
    private GameMode gameMode;
    private int experience;
    private int completedMissions;
    private int failedMissions;

    public Player(String name) {
        this.name = name;
        level = 1;
        gameMode = null;
    }

    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }

    public GameMode getGameMode() {
        return gameMode;
    }

    public int getExperience() {
        return experience;
    }

    public int getCompletedMissions() {
        return completedMissions;
    }

    public int getFailedMissions() {
        return failedMissions;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLevel(int level) {
        if (level >= 1) {
            this.level = level;
        }
    }

    public void setGameMode(GameMode gameMode) {
        this.gameMode = gameMode;
    }

    public void recordMission(boolean success, int reward) {
        if (success) {
            completedMissions++;
            int oldExperience = experience;
            experience += reward;
            level += experience / 100 - oldExperience / 100;
        } else {
            failedMissions++;
        }
    }
}
