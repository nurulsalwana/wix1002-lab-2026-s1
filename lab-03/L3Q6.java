import java.util.Scanner;
import static java.lang.Math.sqrt;

public class L3Q6 {
    public static void main(String[] args) {
        int radius, x, y;

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the radius of the circle: ");
        radius = sc.nextInt();

        System.out.print("Enter the first coordinate: ");
        x = sc.nextInt();

        System.out.print("Enter the second coordinate: ");
        y = sc.nextInt();

        if (sqrt((x*x) + (y*y)) <= radius) {
            System.out.println("The point is inside the circle");
        } else {
            System.out.println("The point is outside the circle");
        }
    }
}
