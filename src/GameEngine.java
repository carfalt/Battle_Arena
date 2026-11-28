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

        System.out.println(attacker.getName() + " attackerade " + target.getName() + " ! ");
        System.out.println("Skada: " + actualDamage);
        showHealth();

    }

    private void performSpecialAbility(Character attacker, Character target){
        int attackerHealthBefore = attacker.getCurrentHealth();
        int targetHealthBefore= target.getCurrentHealth();

        ((SpecialAbility) attacker).useSpecialAbility(target);

        int actualDamage = targetHealthBefore - target.getCurrentHealth();

        int healedHealth = attacker.getCurrentHealth() - attackerHealthBefore;

        System.out.println(attacker.getName() + " använde sin specialförmåga!");

        if(actualDamage > NO_DAMAGE){
            System.out.println("Skada: " + actualDamage);
        }

        if(healedHealth > NO_HEALING ){
            System.out.println("Återställd hälsa: " + healedHealth);
        }
        showHealth();
    }

    private void showHealth(){
        System.out.println("\n--- Aktuell hälsa ----");

        System.out.println(player.getName() + ": " + player.getCurrentHealth() + "/" + player.getHealth());

        System.out.println(opponent.getName() + ": " + opponent.getCurrentHealth() + "/" + opponent.getHealth());
    }

    private void playerTurn(Scanner scanner){

        while(true){
            System.out.println("\nDet är din tur " + player.getName() +  "!");
            System.out.println("1. Vanlig attack");
            System.out.println("2. Specialförmåga");
            System.out.print("Välj handling: ");

            if( !scanner.hasNextInt()){
                System.out.println("Ogiltigt val. Välj 1 eller 2.");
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
                    System.out.println("Ogiltigt val. Välj 1 eller 2.");
            }
        }
    }

    private void computerTurn(){
        System.out.println("\nDatorns tur!");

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
        System.out.println("\n==== MATCHEN BÖRJAR ====");
        showHealth();

        while (player.isAlive() && opponent.isAlive()){

            rounds++;
            System.out.println("\n =====Runda " + rounds + "====");

            playerTurn(scanner);

            if(opponent.isAlive()){
                computerTurn();
            }
        }

       String winner;
        if (player.isAlive()){
            winner = player.getName();
            System.out.println(winner + " vinner!");
        }else{
            winner = opponent.getName();
            System.out.println(winner + " vinner!");
        }

        System.out.println("Antal spelade rundor: " + rounds);

        String result ="Spelare: " + player.getName()
                + ", Karaktär: " + player.getClass().getSimpleName()
                + ", Datorns karaktär: " + opponent.getClass().getSimpleName()
                + ", Vinnare: " + winner
                + ", Antal rundor: " + rounds;

        MatchClient.sendMatchResult(result);
    }
}