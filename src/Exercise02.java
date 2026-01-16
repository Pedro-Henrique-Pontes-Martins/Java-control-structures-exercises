
import java.util.Locale;
import java.util.Scanner;

public class Exercise02 {
    public static void main(String[] args) throws Exception {
        /*make a program that reads two values (x and y), with one decimal place,
         which must represent coordinates of a cartesian plane. 
         After that, show on the screen in which quadrant the point is located. 
         If the point is located on one of the axises, write "x-axis" or "y-axis", 
         depending on the situation. If the point is on the origin, show it in the answer. */ 
        
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        double x , y;

        System.out.println("Type the x-axis coordinate:");
        x = sc.nextDouble();

        System.out.println("Type the y-axis coordinate:");
        y = sc.nextDouble();

        if(x != 0 && y != 0){
            if (x > 0 && y > 0) {
                System.out.printf("The (%.1f, %.1f) coordinate is in the first quadrant.", x, y);
            }
            else if (x < 0 && y > 0) {
                System.out.printf("The (%.1f, %.1f) coordinate is in the second quadrant.", x, y);
            }
            else if (x < 0 && y < 0) {
                System.out.printf("The (%.1f, %.1f) coordinate is in the third quadrant.", x, y);
            }
            else{
                System.out.printf("The (%.1f, %.1f) coordinate is in the fourth quadrant.", x, y);
            }
        }
        else{
            if(x == 0 && y == 0){
                System.out.printf("The (%.1f, %.1f) coordinate is in the origin", x, y);
            }
            else{
                if(x == 0){
                    System.out.printf("The (%.1f, %.1f) coordinate is on the y-axis.", x, y);
                }
                else{
                    System.out.printf("The (%.1f, %.1f) coordinate is on the x-axis.", x, y);
                }
            }
        }

        sc.close();

    }
}
