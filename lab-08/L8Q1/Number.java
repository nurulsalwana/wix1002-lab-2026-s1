// 1. Define a class name Number. The class is used to handle an integer array. The class
//Number will display all the item of the array, the even number, the prime number, the
//maximum number, the minimum number, the average, the square number. Create a
//Tester class to test the program.

import java.util.Random;

//Define a class name Number
public class Number {

    private static final Random generator = new Random();
    private int[] items;

    //no-argument constructor that will fill the array with 10 random numbers between 0 and 100
    //if array size not specified, default size is 10
    public Number() {
        fill(10, 100); 
    }

    //parameterized constructor that will fill the array with numbers between 0 and 100
    //if array size specified, default max value is 100
    public Number (int count) {
        fill(count, 100); 
    }

    //parameterized constructor that will fill the array with numbers between 0 and max
    //if array size specified, max value is specified
    public Number (int count, int max) {
        fill(count, max); 
    }

    //private method to fill the array with random numbers between 0 and max
    private void fill(int count, int max) {
        items = new int[count];

        for (int i = 0; i < count; i++) {
            items[i] = generator.nextInt(max+1);
        }
    }

    //public method to check if a number is prime
    public static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }

        for (int d = 2; d*d <= n; d++) {
            
            if (n%d == 0) {
                return false;

            }
        }
        return true;
    }

    //public method to check if a number is square
    public static boolean isSquare(int n) {
        int root = (int) Math.round(Math.sqrt(n));
        return root * root == n;
    }


    //accessor method to get the maximum number in the array
    public int getMax() {

        int max = items[0];

        for (int value : items) {
            if (value > max) {
                max = value;
            }
        }
        return max;
    }

    //accessor method to get the minimum number in the array
    public int getMin(){

        int min = items[0];

        for (int value : items) {
            if (value < min) {
                min = value;
            }
        }
        return min;
    }

    //accessor method to get the average of the numbers in the array
    public double getAverage() {
        double sum = 0;

        for (int value : items) {
            sum += value;
        }
        return (double) sum / items.length;
    }
    
    private void displayList(String label, String kind) {
        System.out.println(label);
        int shown = 0;

        for (int value : items) {

            boolean show = kind.equals("all")
                        || (kind.equals("even") && value % 2 == 0)
                        || (kind.equals("prime") && isPrime(value))
                        || (kind.equals("square") && isSquare(value));
                    
                    if(show) {
                        System.out.print(" " + value);
                        shown++;
                    }
        }
        //if no number is shown, display "(none)"
        //if number is shown, display a new line
        System.out.println(shown == 0 ? "(none)" : "");
    }

    
    public void display() {

        displayList("Numbers: ", "all");
        displayList("Even: ", "even");
        displayList("Prime: ", "prime");
        displayList("Square: ", "square");
        System.out.println("Minimum: " + getMin());
        System.out.println("Maximum: " + getMax());
        System.out.printf("Average: %.2f%n", getAverage());
    }
}