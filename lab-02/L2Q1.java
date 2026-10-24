import java.util.Scanner;

public class L2Q1 {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Farenheit: ");
        double fahrenheit = sc.nextDouble();

        double celcius = (fahrenheit-32)/1.8;
        System.out.printf("Celcius : %.2f\n", celcius);
    }
}