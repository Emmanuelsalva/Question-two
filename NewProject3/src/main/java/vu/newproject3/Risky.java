/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vu.newproject3;

/**
 *
 * @author DELL
 */
public class Risky {
    public static int risky(int x) {
    try {
        System.out.print("T");
        int result = 10 / x; // If x is 0, this crashes with ArithmeticException!
        System.out.print("R");
        return result;
    } catch (ArithmeticException e) {
        System.out.print("C");
        return -1;
    } finally {
        System.out.print("F");
    }
}
     public static void main(String[] args) {
        System.out.println("--- Testing risky(0) ---");
        int outcome1 = risky(0);
        System.out.println("\nReturned value for risky(0): " + outcome1);

        System.out.println("\n--- Testing risky(2) ---");
        int outcome2 = risky(2);
        System.out.println("\nReturned value for risky(2): " + outcome2);
    }
}
  

    




