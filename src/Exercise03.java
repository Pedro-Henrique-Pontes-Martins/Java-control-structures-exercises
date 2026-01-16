
import java.util.Scanner;

public class Exercise03 {
    public static void main(String[] args) throws Exception {
        /* A gas station wants to know which of its products the clients prefer. Write 
        a code that reads the type of fuel choosed for the client (coding at this way: 1.Alcohol, 2.Gasoline, 3.Diesel, 4.Exit).
        If the user write an invalid number, the program must request another number (until the number to be valid).
        The program must end when the user types "4", show the message "Thank You" and write the number of clients that choosed each product.*/
        
        Scanner sc = new Scanner(System.in);
        int option, gasoline = 0, alcohol = 0, diesel = 0;
        boolean proceed = false;
        
        while(proceed == false){
            System.out.println("\n1. Alcohol");
            System.out.println("2. Gasoline");
            System.out.println("3. Diesel");
            System.out.println("4. Exit");
            System.out.println("Type down the number of the option to choose it:");
            option = sc.nextInt();
            switch (option) {
                case 1:
                    alcohol += 1;
                    break;
                case 2:
                    gasoline += 1;
                    break;
                case 3:
                    diesel += 1;
                    break;
                case 4:
                    proceed = true;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
        
        System.out.println("\nThank You");
        System.out.printf("Alcohol: %s%n", alcohol);
        System.out.printf("Gasoline: %s%n", gasoline);
        System.out.printf("Diesel: %s%n", diesel);

        sc.close();
    
    }
}

