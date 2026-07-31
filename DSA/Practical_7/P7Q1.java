/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package p7;

/**
 *
 * @author Taruc
 */
public class P7Q1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // int [] arr = new int[10] other method;
        // create an array with element being initialised
        int [] arr = {10, 20, 30, 40, 50};
        
        // return the index number for each of the element
        // with its value
        System.out.println("Element\n" + "-".repeat(20));
        
        for(int i = 0; i < arr.length; i++){
            System.out.println("Index " + i + ": " + arr[i]);
        }
    }
    
}
