package src;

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

            int choice = scanner.nextInt();

            //Lägg in felhantering

            if(choice == 1) {
                System.out.println("Match startar: ");
                //Lägga in kod för matchen
            }
            if(choice == 2) {
                System.out.println("Historik: ");
                //Lägga in kod för historik
            }
            if(choice == 3) {
                System.out.println("Battle arena avslutas.");
                break;
            }
        }
    }
}
