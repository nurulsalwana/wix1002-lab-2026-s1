import java.util.Scanner;

public class L2Q2 {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the price of the car: ");
        double P = sc.nextDouble();

        System.out.println("Enter the down payment of the car: ");
        double D = sc.nextDouble();

        System.out.println("Enter the interest rate in %: ");
        double R = sc.nextDouble();

        System.out.println("Enter the loan duration of the car");
        double Y = sc.nextDouble();

        double M = (((P-D)*(1+((R*Y)))/(Y*12)));

        System.out.printf("Monthly Payment : %.2f\n", M);

    }
}