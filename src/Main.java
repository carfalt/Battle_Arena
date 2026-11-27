import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        System.out.println("<BATTLE ARENA>\n");

        while (true) {
            System.out.println("1. Spela en match");
            System.out.println("2. Match historik");
            System.out.println("3. Avsluta");
            System.out.println("Välj ett alternativ: ");

            int choice = scanner.nextInt();
            //Lägg in felhantering

            if(choice == 1) {
                playMatch(scanner);
            }
            if(choice == 2) {
                showHistory(scanner);
            }
            if(choice == 3) {
                System.out.println("Battle arena avslutas.");
                break;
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
