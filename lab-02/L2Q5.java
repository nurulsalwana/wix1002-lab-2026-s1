import java.util.Random;

public class L2Q5 {

    public static void main(String[] args) {
        Random rand = new Random ();

        int number = rand.nextInt(10001);

        int digit1 = number % 10;
        int digit2 = (number / 10) % 10;
        int digit3 = (number / 100) % 10;
        int digit4 = (number / 1000) % 10;
        int digit5 = (number / 10000) % 10;

        int sum = digit1 + digit2 + digit3 + digit4 + digit5;

        System.out.println("Number: " + number);
        System.out.println("First digit: " + digit1);
        System.out.println("Second digit: " + digit2);
        System.out.println("Third digit: " + digit3);
        System.out.println("Fourth digit: " + digit4);
        System.out.println("Fifth digit: " + digit5);
        
        System.out.println("Sum of digits: " + sum);
    }
}