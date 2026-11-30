import java.util.ArrayList;
import java.util.Scanner;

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

    // Main game loop
    public void start() {
        Utils.printHeader("STICKMAN ADVENTURES");

        while (running) {
            displayMenu();
            int choice = Utils.readInt(input, "Enter your choice: ");

            switch (choice) {
                case 1:
                    createPlayer();
                    break;
                case 2:
                    chooseTheme();
                    break;
                case 3:
                    viewPlayer();
                    break;
                case 4:
                    startPlaceholderAdventure();
                    break;
                case 5:
                    addTeammate();
                    break;
                case 6:
                    viewTeammates();
                    break;
                case 7:
                    addAdventurer();
                    break;
                case 8:
                    viewAdventurers();
                    break;
                case 9:
                    performAdventurerActions();
                    break;
                case 10:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        System.out.println("Thanks for playing Stickman Adventures!");
        input.close();
    }

    // Display main menu
    private void displayMenu() {
        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Create Player");
        System.out.println("2. Choose Adventure Theme");
        System.out.println("3. View Player");
        System.out.println("4. Start Adventure (Coming Soon)");
        System.out.println("5. Add Stickman Teammate");
        System.out.println("6. View Stickman Teammates");
        System.out.println("7. Add Adventurer");
        System.out.println("8. View Adventurers");
        System.out.println("9. Perform Adventurer Actions");
        System.out.println("10. Exit");
        System.out.println("===============================");
    }

    // Create the main player
    private void createPlayer() {
        if (player != null) {
            System.out.println("You already created a player.");
            return;
        }

        String name = Utils.readNonEmptyString(
                input, "Enter your player name: ");

        player = new Player(name);
        System.out.println("Welcome, " + player.getName() + "!");
    }

    // Choose one of three adventure themes
    private void chooseTheme() {
        if (player == null) {
            System.out.println("Create a player first.");
            return;
        }

        System.out.println("1. Fantasy Dungeon");
        System.out.println("2. Cyber Hacker");
        System.out.println("3. Space Explorer");

        int theme = Utils.readInt(input, "Choose a theme: ");

        switch (theme) {
            case 1:
                player.setGameMode(GameMode.FANTASY_DUNGEON);
                break;
            case 2:
                player.setGameMode(GameMode.CYBER_HACKER);
                break;
            case 3:
                player.setGameMode(GameMode.SPACE_EXPLORER);
                break;
            default:
                System.out.println("Invalid theme choice.");
                return;
        }

        System.out.println("Theme selected: "
                + player.getGameMode().getDisplayName());
    }

    // View the current player
    private void viewPlayer() {
        if (player == null) {
            System.out.println("Create a player first.");
            return;
        }

        Utils.printHeader("PLAYER INFO");
        System.out.println("Name: " + player.getName());
        System.out.println("Level: " + player.getLevel());
        System.out.println("Theme: "
                + (player.getGameMode() == null
                ? "Not selected"
                : player.getGameMode().getDisplayName()));
    }

    // Placeholder for future gameplay
    private void startPlaceholderAdventure() {
        System.out.println(
                "Adventures will be added in a future week.");
    }

    // Create and store a teammate (Week 2 feature)
    private void addTeammate() {
        if (player == null) {
            System.out.println(
                    "Create a player before adding teammates.");
            return;
        }

        String name = Utils.readNonEmptyString(
                input, "Teammate name: ");

        String role = Utils.readNonEmptyString(
                input, "Teammate role (Scout, Builder, etc.): ");

        CrewMember teammate = new CrewMember(name, role);
        teammates.add(teammate);

        System.out.println("Added teammate: " + teammate.getName());
    }

    // Display existing teammates (Week 2 feature)
    private void viewTeammates() {
        Utils.printHeader("YOUR STICKMAN TEAM");

        if (teammates.isEmpty()) {
            System.out.println(
                    "No teammates yet. Use option 5 to add one.");
            return;
        }

        for (int i = 0; i < teammates.size(); i++) {
            System.out.println((i + 1) + ". "
                    + teammates.get(i).getSummary());
        }
    }

    // Create a subclass object and store it as a Character reference.
    private void addAdventurer() {
        if (player == null) {
            System.out.println("Create a player before adding adventurers.");
            return;
        }

        System.out.println("\nChoose an adventurer type:");
        System.out.println("1. Warrior (Fantasy Dungeon)");
        System.out.println("2. Hacker (Cyber Hacker)");
        System.out.println("3. Explorer (Space Explorer)");

        int type = Utils.readInt(input, "Enter type: ");
        if (type < 1 || type > 3) {
            System.out.println("Invalid adventurer type.");
            return;
        }

        String name = Utils.readNonEmptyString(
                input, "Enter adventurer name: ");

        int power = Utils.readInt(input, "Enter adventurer power (1 or more): ");
        while (power < 1) {
            System.out.println("Power must be at least 1.");
            power = Utils.readInt(input, "Enter adventurer power (1 or more): ");
        }

        Character adventurer;
        switch (type) {
            case 1:
                adventurer = new Warrior(name, power);
                break;
            case 2:
                adventurer = new Hacker(name, power);
                break;
            default:
                adventurer = new Explorer(name, power);
                break;
        }

        adventurers.add(adventurer);
        System.out.println("Added "
                + adventurer.getClass().getSimpleName() + ": "
                + adventurer.getName());
    }

    // Display subclass objects from an ArrayList<Character>.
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
                    + " | Power: " + adventurer.getPower());
        }
    }

    // Dynamic dispatch: each Character calls its own overridden method.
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
}