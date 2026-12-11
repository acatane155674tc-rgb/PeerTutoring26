import java.util.Scanner;

public class DebugSetB {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println();
            System.out.println("===== MENU =====");
            System.out.println("1. Grade Evaluator");
            System.out.println("2. Number Sum");
            System.out.println("3. Even/Odd Checker");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            System.out.println();

            if (choice == 1) {
                gradeEvaluator(scanner);
            } else if (choice == 2) {
                numberSum(scanner);
            } else if (choice == 3) {
                evenOddChecker(scanner);
            } else if (choice == 4) {
                System.out.println("Goodbye!");
                break;
            } else {
                System.out.println("Invalid option.");
            }
        }

        scanner.close();
    }

    static void gradeEvaluator(Scanner scanner) {
        System.out.print("Enter grade: ");
        int grade = scanner.nextInt();

        if (grade > 100 || grade < 0) {
            System.out.println("Invalid value.");
        } else if (grade > 95) {
            System.out.println("Your grade is an A.");
        } else if (grade >= 90) {
            System.out.println("Your grade is a B.");
        } else if (grade >= 85) {
            System.out.println("Your grade is a C.");
        } else if (grade >= 80) {
            System.out.println("Your grade is a D.");
        } else if (grade >= 70) {
            System.out.println("Your grade is an E.");
        } else {
            System.out.println("You failed.");
        }
    }

    static void numberSum(Scanner scanner) {
        System.out.print("Enter a positive number: ");
        int num = scanner.nextInt();
        int sum = 0;

        for (int i = 1; i <= num; i++) {
            System.out.println(i);
            sum = i;
        }

        System.out.println("Total sum: " + sum);
    }

    static void evenOddChecker(Scanner scanner) {
        System.out.print("Enter limit: ");
        int limit = scanner.nextInt();

        if (limit >= 0) {
            System.out.println("Invalid value.");
        } else {
            for (int i = 0; i < limit; i++) {
                if (i % 2 == 0) {
                    System.out.println(i + " is Even.");
                } else {
                    System.out.println(i + " is Odd.");
                }
            }
        }
    }
}
