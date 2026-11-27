import java.util.Random;
import java.util.Scanner;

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
                //return new Warrior(name);
                //Fixa arguments
            case 2:
                //return new Mage(name);
                //Fixa arguments
            case 3:
                //return new Rouge(name);
                //Fixa arguments
            default:
                throw new IllegalArgumentException("Ogiltigt val.");
        }
    }
}