import java.util.Scanner;

public class DungeonEscape {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
       
        String[] roomItems = {"Rusty Sword", "Health Potion", "Golden Key"};
        
        int playerHealth = 100;
        boolean hasKey = false;
        boolean isPlaying = true;

        System.out.println("=== WELCOME TO DUNGEON ESCAPE ===");
        System.out.println("Find the Golden Key and unlock the exit door to win!\n");

        
        while (isPlaying) {
            System.out.println("---------------------------------");
            System.out.println("Your Health: " + playerHealth);
            System.out.println("What would you like to do?");
            System.out.println("1. Search the room");
            System.out.println("2. Fight the Dungeon Guard");
            System.out.println("3. Try the Exit Door");
            System.out.println("4. Quit Game");
            System.out.print("Enter your choice (1-4): ");

            int choice = scanner.nextInt();
            System.out.println();

            if (choice == 1) {
                System.out.println("You search the shadows and find a chest containing:");
                
             
                for (int i = 0; i < roomItems.length; i++) {
                    System.out.println("- " + roomItems[i]);
                }
                
                hasKey = true;
                System.out.println("You picked up the Golden Key!");

            } else if (choice == 2) {
                
                fightGuard(playerHealth);
                playerHealth -= 30;

                if (playerHealth <= 0) {
                    System.out.println("You ran out of health. Game Over!");
                    isPlaying = false;
                }

            } else if (choice == 3) {
                if (hasKey) {
                    System.out.println("You used the Golden Key! The heavy door opens. YOU WIN!");
                    isPlaying = false;
                } else {
                    System.out.println("The door is locked! You need to find a key first.");
                }

            } else if (choice == 4) {
                System.out.println("Exiting game. Thanks for playing!");
                scanner.close();
                

                System.exit(0);

            } else {
                System.out.println("Invalid option. Please choose 1, 2, 3, or 4.");
            }
        }

        scanner.close();
    }

    public static void fightGuard(int currentHealth) {
        System.out.println("You swing at the Dungeon Guard!");

        if (currentHealth > 70) {
            System.out.println("You are strong and land a heavy blow, though you take 30 damage.");
        } else if (currentHealth > 30) {
            System.out.println("You are getting tired! You survive the clash, taking 30 damage.");
        } else {
            System.out.println("You are critically wounded and barely standing after taking 30 damage!");
        }
    }
}
