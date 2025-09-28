import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int age;

        System.out.print("Enter your age: ");
        if (in.hasNextInt()) {
            age = in.nextInt();
            in.nextLine();

            if (age < 21) {
                System.out.printf("You DO NOT get a paper wrist band!\n");
            }
            else
            {
                System.out.printf("You DO get a paper wrist band.\n");
            }
        }
        else
        {
            String trash = in.nextLine();
            System.out.println("Invalid input: " + trash);
            System.out.println("Exiting... Run the program again.");
        }
    }
}