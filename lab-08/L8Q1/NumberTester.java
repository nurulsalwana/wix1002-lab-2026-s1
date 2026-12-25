public class NumberTester {
    public static void main(String[] args) {
        
        Number a = new Number(); // generate 10 random integers within 0 to 100
        Number b = new Number(5); // generate 5 random integers within 0 to 100
        Number c = new Number(5, 50); // generate 5 random integers within 0 to 50

        System.out.print("--- a ---\n");
        a.display();
        System.out.print("--- b ---\n");
        b.display();
        System.out.print("--- c ---\n");
        c.display();
    }
}
