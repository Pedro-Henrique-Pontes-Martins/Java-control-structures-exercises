
import java.util.Scanner;

public class Exercise04 {
    public static void main(String[] args) throws Exception {
        /* Make a code that reads an integer number N and calcs all 
        its divisors */

        Scanner sc = new Scanner(System.in);

        System.out.println("Type a number:");
        int N = sc.nextInt();
        System.out.printf("The divisors of %s are:\n", N);

        for(int i = 1; i <= N; i++) {
            if(N%i == 0) {
                System.out.println(i);
            }
        }

        sc.close();
    }
}
