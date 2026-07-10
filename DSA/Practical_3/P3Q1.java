/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package p3;

/**
 *
 * @author Taruc
 */
public class P3Q1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int n = 1000;
        
        // O(n) loop
        long startTime = System.nanoTime();
        for(int i = 0; i < n; i++){
            // can use any constant-time operation involving i 
            int temp = i * 2; // O(1)
        }
        
        long endTime = System.nanoTime();
        System.out.println("O(n) loop time : " + (endTime - startTime) + " ns");
        
        // (n^2) loop
        startTime = System.nanoTime();
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                // can use any constant-time operation
                // involving i and j
                int temp = i + j;
            }
        }
        
        endTime = System.nanoTime();
        System.out.println("O(n^2) loop time : " + (endTime - startTime) + " ns");
    }
    
}
