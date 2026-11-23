
import java.util.ArrayList;
import java.util.Scanner;

public class Game {

    private final Scanner input;
    private final ArrayList<CrewMember> teammates;
    private Player player;
    private boolean running;

    public Game() {
        input = new Scanner(System.in);
        teammates = new ArrayList<>();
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
        System.out.println("7. Exit");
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

    // Create and store a teammate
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

        // Store the new object in our ArrayList
        teammates.add(teammate);

        System.out.println("Added teammate: "
                + teammate.getName());
    }

    // Display all teammates stored in the ArrayList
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
}
