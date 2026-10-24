import java.util.Random;

public class L2Q3 {

    public static void main(String[] args) {
        Random rand = new Random ();
        int a = rand.nextInt(41)+10;
        int b = rand.nextInt(41)+10;
        int c = rand.nextInt(41)+10;

        double sum = a+b+c;
        double average = sum/3;

        System.out.println("Int a: " + a + " Int b: " + b + " Int c: " + c);
        System.out.println("Sum of the numbers: " + sum);
        System.out.printf("Average of the numbers: %.2f\n", average);

    }
}