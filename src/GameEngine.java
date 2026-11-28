import java.util.Random;

public class GameEngine {
    private final Character player;
    private final Character opponent;
    private int rounds = 0;
    private final Random random = new Random();

    public GameEngine(Character player, Character opponent) {
        this.player = player;
        this.opponent = opponent;
    }

    public static Character createCharacter(int choice, String name) {
        switch (choice) {
            case 1:
                return new Warrior(name);
            case 2:
                return new Mage(name);
            case 3:
                return new Rouge(name);
            default:
                throw new IllegalArgumentException("Ogiltigt val.");
        }
    }

    public static Character createRandomOpponent() {
        int choice = new Random().nextInt(3) + 1;
        return createCharacter(choice,"Datorn");
    }
    //Lägga till executeturn, dvs hur mycket dmg en attack gör och på vem, computeraction m.m.
}