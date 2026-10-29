import java.util.Random;

public class L3Q2 {
    public static void main(String[] args) {
        Random rand = new Random ();

        int randomNumber = rand.nextInt(6);

        switch (randomNumber) {
            case 0:
                System.out.println(randomNumber + " is zero");
                break;
            case 1:
                System.out.println(randomNumber + " is one");
                break;
            case 2:
                System.out.println(randomNumber + " is two");
                break;
            case 3:
                System.out.println(randomNumber + " is three");
                break;
            case 4:
                System.out.println(randomNumber + " is four");
                break;
            case 5:
                System.out.println(randomNumber + " is five");
                break;
        }
    }
}