import java.util.Scanner;

public class L3Q3 {
    public static void main(String[] args) {
        double salesVolume;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter total sales volume: ");
        salesVolume = sc.nextDouble();
        
        double commission ;

        if (salesVolume <= 100) {
            commission = ((salesVolume * 5) / 100);
            System.out.printf("Total commission: %.2f\n", commission);
        } else if (salesVolume > 100 && salesVolume <= 500) {
            commission = ((salesVolume * 7.5) / 100);
            System.out.printf("Total commission: %.2f\n", commission);
        } else if (salesVolume > 500 && salesVolume <= 1000) {
            commission = ((salesVolume * 10) / 100);
            System.out.printf("Total commission: %.2f\n", commission);
        } else if (salesVolume > 1000) {
            commission = ((salesVolume * 12.5) / 100);
            System.out.printf("Total commission: %.2f\n", commission);
        } else {
            System.out.println("Invalid sales volume");
        }
    }
}
