import java.util.Scanner;

public class L3Q1 {
    public static void main(String[] args) {
        int firstInt, secondInt;
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        firstInt = scanner.nextInt();
        System.out.print("Enter the second number: ");
        secondInt = scanner.nextInt();
        System.out.println("Enter the operand");
        char operator = scanner.next().charAt(0);

        int result;

        switch (operator) {
            case '+':
                result = firstInt + secondInt;
                System.out.println(firstInt + " + " + secondInt + " = " + result);
                break;
            case '-':
                result = firstInt - secondInt;
                System.out.println(firstInt + " - " + secondInt + " = " + result);
                break;
            case '*':
                result = firstInt * secondInt;
                System.out.println(firstInt + " * " + secondInt + " = " + result);
                break;
            case '/':
                result = firstInt / secondInt;
                System.out.println(firstInt + " / " + secondInt + " = " + result    );
                break;
            case '%':
                result = firstInt % secondInt;
                System.out.println(firstInt + " % " + secondInt + " = " + result);
                break;
        }
    }
}                                                               