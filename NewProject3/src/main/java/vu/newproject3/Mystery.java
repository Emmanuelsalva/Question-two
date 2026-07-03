/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vu.newproject3;

/**
 *
 * @author DELL
 */
public class Mystery {
    public static int magicMethod() {
    try {
        System.out.println("Inside Try");
        return 10;
    } catch (Exception e) {
        System.out.println("Inside Catch");
        return 20;
    } finally {
        System.out.println("Inside Finally");
        return 30; 
    }
}
     public static void main(String[] args) {
        System.out.println("--- Starting Program ---");
        
        // Call the magicMethod and capture what it returns
        int result = magicMethod();
        
        // Print the value returned to the caller
        System.out.println("Returned Value: " + result);
        
        System.out.println("--- End of Program ---");
    }

    
}
