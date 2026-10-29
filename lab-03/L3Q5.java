import java.util.Scanner;

public class L3Q5 {
    public static void main(String[] args) {
        int a, b, c, d, e, f;
        int x, y;

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value for a: ");
        a = sc.nextInt();
        System.out.print("Enter value for b: ");
        b = sc.nextInt();
        System.out.print("Enter value for c: ");
        c = sc.nextInt();
        System.out.print("Enter value for d: ");
        d = sc.nextInt();
        System.out.print("Enter value for e: ");
        e = sc.nextInt();
        System.out.print("Enter value for f: ");
        f = sc.nextInt();

        if (( (a     * d) - (b * c)) == 0) {
            System.out.println("The equation has no solution");
        } else {
            x = ((e * d) - (b * f)) / ((a * d) - (b * c));
            y = ((a * f) - (e * c)) / ((a * d) - (b * c));
            System.out.printf("x = %d, y = %d\n", x, y);
        }

    }
}