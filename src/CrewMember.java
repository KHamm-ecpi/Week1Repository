
public class CrewMember {

    private String name;
    private String role;
    private int level;

    // Constructor for creating a new teammate
    public CrewMember(String name, String role) {
        this.name = name;
        this.role = role;
        this.level = 1;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    // Display the teammate's information
    public String getSummary() {
        return name + " | Role: " + role + " | Level: " + level;
    }
}
