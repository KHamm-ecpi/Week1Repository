
import java.util.ArrayList;
import java.util.Scanner;
import java.util.NoSuchElementException;

public class Game {

    private final Scanner input;
    private final ArrayList<CrewMember> teammates;
    private final ArrayList<Character> adventurers;
    private Player player;
    private boolean running;

    public Game() {
        input = new Scanner(System.in);
        teammates = new ArrayList<>();
        adventurers = new ArrayList<>();
        running = true;
    }

    public void start() {
        Utils.printHeader("STICKMAN ADVENTURES");

        try {
            while (running) {
                displayMenu();
                int choice = readChoice("Enter your choice: ", 1, 11);

                switch (choice) {
                    case 1: createPlayer(); break;
                    case 2: chooseTheme(); break;
                    case 3: viewPlayer(); break;
                    case 4: startAdventure(); break;
                    case 5: addTeammate(); break;
                    case 6: viewTeammates(); break;
                    case 7: addAdventurer(); break;
                    case 8: viewAdventurers(); break;
                    case 9: performAdventurerActions(); break;
                    case 10: running = false; break;
                    case 11: restAdventurers(); break;
                }
            }
        } catch (NoSuchElementException e) {
            // End the session safely if the input stream closes.
            running = false;
            System.out.println("\nInput closed. Ending the game.");
        } finally {
            displaySessionSummary();
            System.out.println("Thanks for playing Stickman Adventures!");
            input.close();
        }
    }

    private void displaySessionSummary() {
        Utils.printHeader("FINAL SESSION SUMMARY");

        if (player != null) {
            displayPlayerStats();
        } else {
            System.out.println("No player created.");
        }

        System.out.println("Teammates: " + teammates.size());
        System.out.println("Adventurers: " + adventurers.size());
    }

    private void displayMenu() {
        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Create Player");
        System.out.println("2. Choose Adventure Theme");
        System.out.println("3. View Player Progress");
        System.out.println("4. Start Adventure Mission");
        System.out.println("5. Add Stickman Teammate");
        System.out.println("6. View Stickman Teammates");
        System.out.println("7. Add Adventurer");
        System.out.println("8. View Adventurers");
        System.out.println("9. Perform Adventurer Actions");
        System.out.println("10. Exit");
        System.out.println("11. Rest Adventurers");
        System.out.println("===============================");
    }

    // Validate numeric choices before using them.
    private int readChoice(String prompt, int min, int max) {
        int choice = Utils.readInt(input, prompt);

        while (choice < min || choice > max) {
            System.out.println("Please enter a number from "
                    + min + " to " + max + ".");
            choice = Utils.readInt(input, prompt);
        }

        return choice;
    }

    private void createPlayer() {
        if (player != null) {
            System.out.println("You already created a player.");
            return;
        }

        String name = Utils.readNonEmptyString(input,
                "Enter your player name: ");

        player = new Player(name);

        System.out.println("Welcome, " + player.getName() + "!");
    }

    private void chooseTheme() {
        if (player == null) {
            System.out.println("Create a player first.");
            return;
        }

        System.out.println("1. Fantasy Dungeon");
        System.out.println("2. Cyber Hacker");
        System.out.println("3. Space Explorer");

        int theme = readChoice("Choose a theme: ", 1, 3);

        switch (theme) {
            case 1: player.setGameMode(GameMode.FANTASY_DUNGEON); break;
            case 2: player.setGameMode(GameMode.CYBER_HACKER); break;
            case 3: player.setGameMode(GameMode.SPACE_EXPLORER); break;
        }

        System.out.println("Theme selected: "
                + player.getGameMode().getDisplayName());
    }

    private void viewPlayer() {
        if (player == null) {
            System.out.println("Create a player first.");
            return;
        }

        Utils.printHeader("PLAYER PROGRESS");
        displayPlayerStats();
    }

    private void displayPlayerStats() {
        System.out.println("Name: " + player.getName());
        System.out.println("Level: " + player.getLevel());
        System.out.println("XP: " + player.getExperience());

        System.out.println("Theme: " + (player.getGameMode() == null
                ? "Not selected" : player.getGameMode().getDisplayName()));

        System.out.println("Missions Completed: "
                + player.getCompletedMissions());

        System.out.println("Missions Failed: "
                + player.getFailedMissions());
    }

    private void addTeammate() {
        if (player == null) {
            System.out.println("Create a player before adding teammates.");
            return;
        }

        String name = Utils.readNonEmptyString(input, "Teammate name: ");

        String role = Utils.readNonEmptyString(input,
                "Teammate role (Scout, Builder, etc.): ");

        CrewMember teammate = new CrewMember(name, role);
        teammates.add(teammate);

        System.out.println("Added teammate: " + teammate.getName());
    }

    private void viewTeammates() {
        Utils.printHeader("YOUR STICKMAN TEAM");

        if (teammates.isEmpty()) {
            System.out.println("No teammates yet. Use option 5 to add one.");
            return;
        }

        for (int i = 0; i < teammates.size(); i++) {
            System.out.println((i + 1) + ". "
                    + teammates.get(i).getSummary());
        }
    }

    private void addAdventurer() {
        if (player == null) {
            System.out.println("Create a player before adding adventurers.");
            return;
        }

        System.out.println("\nChoose an adventurer type:");
        System.out.println("1. Warrior (Fantasy Dungeon)");
        System.out.println("2. Hacker (Cyber Hacker)");
        System.out.println("3. Explorer (Space Explorer)");

        int type = readChoice("Enter type: ", 1, 3);

        String name = Utils.readNonEmptyString(input,
                "Enter adventurer name: ");

        int power = readChoice("Enter adventurer power (1-100): ",
                1, 100);

        Character adventurer;

        switch (type) {
            case 1: adventurer = new Warrior(name, power); break;
            case 2: adventurer = new Hacker(name, power); break;
            default: adventurer = new Explorer(name, power); break;
        }

        adventurers.add(adventurer);

        System.out.println("Added " + adventurer.getClass().getSimpleName()
                + ": " + adventurer.getName());
    }

    private void viewAdventurers() {
        Utils.printHeader("YOUR ADVENTURERS");

        if (adventurers.isEmpty()) {
            System.out.println("No adventurers yet. Use option 7 to add one.");
            return;
        }

        for (int i = 0; i < adventurers.size(); i++) {
            Character adventurer = adventurers.get(i);

            System.out.println((i + 1) + ". "
                    + adventurer.getClass().getSimpleName()
                    + " | " + adventurer.getName()
                    + " | Power: " + adventurer.getPower()
                    + " | Health: " + adventurer.getHealth() + "/100"
                    + " | XP: " + adventurer.getExperience());
        }
    }

    private void performAdventurerActions() {
        Utils.printHeader("ADVENTURER SPECIAL ABILITIES");

        if (adventurers.isEmpty()) {
            System.out.println("No adventurers yet. Use option 7 to add one.");
            return;
        }

        for (Character adventurer : adventurers) {
            System.out.println(adventurer.getClass().getSimpleName()
                    + ": " + adventurer.performAction());
        }
    }

    // Choose a mission based on the player's selected theme.
    private Mission createMission() {
        switch (player.getGameMode()) {
            case FANTASY_DUNGEON:
                return new Mission("Explore the Ancient Dungeon", 60);

            case CYBER_HACKER:
                return new Mission("Infiltrate the Cyber Facility", 70);

            default:
                return new Mission("Explore the Abandoned Space Station", 80);
        }
    }

    private void startAdventure() {
        if (player == null) {
            System.out.println("Create a player first.");
            return;
        }

        if (player.getGameMode() == null) {
            System.out.println("Choose an adventure theme first.");
            return;
        }

        if (adventurers.isEmpty()) {
            System.out.println("Add an adventurer using option 7 first.");
            return;
        }

        Mission mission = createMission();

        System.out.println("Mission: " + mission.getTitle());
        System.out.println("Required Power: " + mission.getRequiredPower());

        viewAdventurers();

        int selection = readChoice("Select an adventurer (0 to cancel): ",
                0, adventurers.size());

        if (selection == 0) {
            return;
        }

        Character adventurer = adventurers.get(selection - 1);

        if (adventurer.getHealth() == 0) {
            System.out.println("This adventurer needs to rest. Use option 11.");
            return;
        }

        int oldHealth = adventurer.getHealth();
        int oldXP = adventurer.getExperience();
        int oldLevel = player.getLevel();

        mission.attemptMission(adventurer);
        player.recordMission(mission.isCompleted(), Mission.XP_REWARD);

        Utils.printHeader("MISSION RESULTS");

        System.out.println("Mission: " + mission.getTitle());
        System.out.println(adventurer.performAction());

        System.out.println(mission.isCompleted()
                ? "Mission Successful!" : "Mission Failed!");

        System.out.println("Health: " + oldHealth
                + " -> " + adventurer.getHealth());

        System.out.println("XP: " + oldXP
                + " -> " + adventurer.getExperience());

        System.out.println("Player XP: " + player.getExperience());
        System.out.println("Player Level: " + player.getLevel());

        System.out.println("Missions Completed: "
                + player.getCompletedMissions());

        System.out.println("Missions Failed: "
                + player.getFailedMissions());

        if (player.getLevel() > oldLevel) {
            System.out.println("LEVEL UP!");
        }

        // Successful missions also improve the support team.
        if (mission.isCompleted() && !teammates.isEmpty()) {
            System.out.println("Team progression:");

            for (CrewMember teammate : teammates) {
                teammate.setLevel(teammate.getLevel() + 1);

                System.out.println(teammate.getName() + " reached level "
                        + teammate.getLevel() + "!");
            }
        }
    }

    private void restAdventurers() {
        if (adventurers.isEmpty()) {
            System.out.println("No adventurers yet. Use option 7 to add one.");
            return;
        }

        Utils.printHeader("ADVENTURER RECOVERY");

        for (Character adventurer : adventurers) {
            int oldHealth = adventurer.getHealth();
            adventurer.restoreHealth();

            System.out.println(adventurer.getName() + " Health: "
                    + oldHealth + " -> " + adventurer.getHealth());
        }
    }
}
