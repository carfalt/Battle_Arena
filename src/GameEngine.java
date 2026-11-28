import java.util.Random;
import java.util.Scanner;

public class GameEngine {
    private final Character player;
    private final Character opponent;
    private int rounds = 0;
    private final Random random = new Random();
    private static final int NO_DAMAGE = 0;
    private static final int NO_HEALING = 0;

    public GameEngine(Character player, Character opponent) {
        this.player = player;
        this.opponent = opponent;
    }


    public static Character createRandomOpponent(){
     CharacterType[] types =CharacterType.values();

     int randomIndex = new Random().nextInt(types.length);
     CharacterType characterType = types[randomIndex];

     return CharacterFactory.createCharacter(characterType, "Datorn");
    }

    private void performAttack(Character attacker, Character target){

        int healthBefore = target.getCurrentHealth();
        attacker.attack(target);

        int actualDamage = healthBefore - target.getCurrentHealth();

        System.out.println(attacker.getName() + " attacked " + target.getName() + " ! ");
        System.out.println("Damage: " + actualDamage);
        showHealth();

    }

    private void performSpecialAbility(Character attacker, Character target){
        int attackerHealthBefore = attacker.getCurrentHealth();
        int targetHealthBefore= target.getCurrentHealth();

        ((SpecialAbility) attacker).useSpecialAbility(target);

        int actualDamage = targetHealthBefore - target.getCurrentHealth();

        int healedHealth = attacker.getCurrentHealth() - attackerHealthBefore;

        System.out.println(attacker.getName() + " used SPECIAL! ");

        if(actualDamage > NO_DAMAGE){
            System.out.println("Damage: " + actualDamage);
        }

        if(healedHealth > NO_HEALING ){
            System.out.println("Recovered HP: " + healedHealth);
        }
        showHealth();
    }

    private void showHealth(){
        System.out.println("\n--- Current HP ----");

        System.out.println(player.getName() + ": " + player.getCurrentHealth() + "/" + player.getHealth());

        System.out.println(opponent.getName() + ": " + opponent.getCurrentHealth() + "/" + opponent.getHealth());
    }

    private void playerTurn(Scanner scanner){

        while(true){
            System.out.println("\n" + player.getName() + "´s turn! ");
            System.out.println("1. ATTACK");
            System.out.println("2. SPECIAL");
            System.out.print("Choose your action: ");

            if( !scanner.hasNextInt()){
                System.out.println("Invalid input. please enter 1 or 2.");
                scanner.nextLine();
                continue;
            }

            int choice =scanner.nextInt();
            scanner.nextLine();

            switch (choice){
                case  1:
                    performAttack(player, opponent);
                    return;
                case 2:
                    performSpecialAbility(player, opponent);
                    return;
                default:
                    System.out.println("invalid choice. choose 1 or 2.");
            }
        }
    }

    private void computerTurn(){
        System.out.println("\n" + opponent.getName() + "s turn!");

        int choice =random.nextInt(2);

        switch (choice){
            case 0:
                performAttack(opponent, player);
                break;
            case 1:
                performSpecialAbility(opponent, player);
                break;
        }
    }

    public void startGame(Scanner scanner ){
        System.out.println("\n The Battle Begins!");
        showHealth();

        while (player.isAlive() && opponent.isAlive()){

            rounds++;
            System.out.println("\n =====Round " + rounds + "====");

            playerTurn(scanner);

            if(opponent.isAlive()){
                computerTurn();
            }
        }

        System.out.println("\n ==== GAME OVER ====");

        if(player.isAlive()){
            System.out.println(player.getName() + " wins!");
        } else{
            System.out.println(opponent.getName() + " wins!");
        }
        System.out.println("Rounds played: " + rounds);
    }
}