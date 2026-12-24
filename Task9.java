package workshop5;

class Player {
    String name;

    Player(String name) {
        this.name = name;
    }

    void display() {
        System.out.println("Player: " + name);
    }
}

class Team {
    private Player p1;
    private Player p2;

    Team() {
        p1 = new Player("Riwaj");
        p2 = new Player("Shyam");
    }

    void displayPlayers() {
        p1.display();
        p2.display();
    }
}

public class Task9{
    public static void main(String[] args) {

        Team team = new Team();

        team.displayPlayers();

        team = null;

        // Players cannot be accessed independently
        System.out.println("Team is removed.");
    }
}
