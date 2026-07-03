/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package vu.newproject3;

/**
 *
 * @author DELL
 */
public class NewProject3 {

    public static  int main(String[] args) {
        //public static int (String[] args) {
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

    }

