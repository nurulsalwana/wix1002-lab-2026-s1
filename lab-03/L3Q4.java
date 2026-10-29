import java.util.Scanner;

public class L3Q4 {
    public static void main(String[] args) {
        int player1Dice1, player1Dice2, player2Dice1, player2Dice2;
        int player1Score, player2Score;

        Scanner sc = new Scanner(System.in);
        System.out.print("First player rolls Dice one: ");
        player1Dice1 = sc.nextInt();

        System.out.print("First player rolls Dice two: ");
        player1Dice2 = sc.nextInt();    

        System.out.print("Second player rolls Dice one: ");
        player2Dice1 = sc.nextInt();

        System.out.print("Second player rolls Dice two: ");
        player2Dice2 = sc.nextInt();

        player1Score = player1Dice1 + player1Dice2;
        player2Score = player2Dice1 + player2Dice2;

        if (player1Score > player2Score) {
            System.out.println("First player wins");
        } else if (player2Score > player1Score) {
            System.out.println("Second player wins");
        } else if (player1Score == player2Score) {
            System.out.println("It's a tie");
        }
    }
}