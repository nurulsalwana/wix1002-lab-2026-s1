       import java.util.Scanner;
       
       public class L2Q6 {
            public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);
                System.out.println("Enter the amount of water in gram : ");
                double M = sc.nextDouble();

                System.out.println("Enter the initial temperature in Fahrenheit : ");
                double temp1 = sc.nextDouble();

                System.out.println("Enter the final temperature in Fahrenheit : ");
                double temp2 = sc.nextDouble();

                double initialTemp = (temp1-32)/1.8;
                double finalTemp = (temp2-32)/1.8;

                double Q = M * (finalTemp - initialTemp) * 4184;
                System.out.printf("The energy needed is: %e\n.", Q);
            }
        }