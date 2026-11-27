import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("<BATTLE ARENA>\n");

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
        System.out.println("\n<Start>");
        //Lägga in kod för matchen
    }
    private static void showHistory(Scanner scanner) {
        System.out.println("\n<Historik>");
        //Lägga in kod för historik
    }
}
