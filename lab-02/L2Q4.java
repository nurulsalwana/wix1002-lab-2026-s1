import java.util.Scanner;

public class L2Q4 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of seconds: ");
        int userInput = sc.nextInt();

        int hours = userInput / 3600;
        int minutes = (userInput % 3600) / 60;    //remainder of seconds to minutes
        int seconds = userInput % 60;

        System.out.println(userInput + " seconds is " + hours + " hours, " + minutes + " minutes, and " + seconds + " seconds.");

    }
}