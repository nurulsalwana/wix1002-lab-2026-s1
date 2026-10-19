/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l1q4;

/**
 *
 * @author USER
 */
public class SalesChart {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String[] months = {"Jan", "Feb", "March", "Apr", "May", "Jun"};
        int[] amounts = {2500, 1600, 2000, 2700, 3200, 800};
        System.out.println("Product A sales, 2016");
        System.out.println("Scale: one * represents 100 units");
        for (int i = 0; i < amounts.length; i++) {
            String bar = "*".repeat(amounts[i] / 100);
            System.out.printf("%-3s %-32s %4d%n",months[i], bar, amounts[i]);
        }
    }
    
}
