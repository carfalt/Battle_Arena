import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("<BATTLE ARENA>\n");

        MatchServer.startServer();

        while (true) {
            System.out.println("1. Spela en match");
            System.out.println("2. Match historik");
            System.out.println("3. Avsluta");
            System.out.println("Välj ett alternativ: ");

            if(scanner.hasNextInt()){
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        playMatch(scanner);
                        break;
                    case 2:
                        showHistory(scanner);
                        break;
                    case 3:
                        System.out.println("Avslutar Battle Arena.");
                        return;

                        default:
                            System.out.println("\nOgiltigt val, välj 1, 2 eller 3.\n");
                            break;
                }
            }
            else {
                System.out.println("\nFelaktig inmatning, skriv en siffra.\n");
                scanner.nextLine();
            }
        }
    }
    private static void playMatch(Scanner scanner) {
        System.out.println("\n Ange ditt namn: ");
        String playerName = scanner.nextLine().trim();

        while(playerName.isEmpty()){
            System.out.println("Namnet får inte vara tomt. Försök igen: ");
            playerName = scanner.nextLine().trim();
        }
        System.out.println("\nVälj din karaktär:");
        System.out.println("1.Warrior");
        System.out.println("2.Mage");
        System.out.println("3.Rouge");

        int choice;

        while (true){
            System.out.println("Ditt val: ");

            if(!scanner.hasNextInt()){
                System.out.println("Skriv en siffra mellan 1 och 3.");
                scanner.nextLine();
                continue;

            }

            choice= scanner.nextInt();
            scanner.nextLine();
            if(choice >= 1 && choice <= 3){
                break;
            }

            System.out.println("Ogiltigt val. Försök igen. ");
        }

        CharacterType selectedType = CharacterType.values()[choice -1];

        Character player = CharacterFactory.createCharacter(selectedType, playerName);

        Character opponent = GameEngine.createRandomOpponent();

        System.out.println("\nDatorn valde: " + opponent.getClass().getSimpleName());
        GameEngine game = new GameEngine(player, opponent);
        game.startGame(scanner);

    }


    private static void showHistory(Scanner scanner) {
        System.out.println("\n==== Matchhistorik ====");

        try{
            java.util.List<String> history = HistoryManager.readHistory();

            if(history.isEmpty()){
                System.out.println("Ingen sparad matchhistorik ännu.");
                return;
            }
            for(int i=0; i < history.size(); i++){
                System.out.println((i +1)+ ". "+ history.get(i));
            }

        } catch (RuntimeException e) {
            System.out.println("Kunde inte läsa matchhistorik. "+ e.getMessage());
        }
    }
}
