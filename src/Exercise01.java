import java.util.Scanner;

public class Exercise01 {
    public static void main(String[] args) throws Exception {
        //1. Write a code where the user informs a number and it shows on the screen the multiplication table of this number to 1 until 10.

        Scanner scanner = new Scanner(System.in);

        System.out.println("Write down the number:");
        var number = scanner.nextInt();

        System.out.printf("The multiplication table of %s is: \n", number);

        for(int i = 1; i <= 10; i++){
            System.out.printf("%s x %s = %s \n", number, i, number * i);
        }

        scanner.close();
    }
}
