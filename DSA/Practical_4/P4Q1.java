/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practical4;

/**
 *
 * @author Taruc
 */
public class P4Q1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       getTime(100_00_00);
       getTime(10_00_00_00);
       getTime(100_00_00_00);
       getTime(10_00_00_00_00);
    }
    
    // getTime method
    public static void getTime(long n){
        // record down the start time in ms
        long startTime = System.currentTimeMillis();
        long k = 0;
        for(int i = 1; i <= n; i++){
            k = k + 5;
        }
        long endTime = System.currentTimeMillis();
        long timeTaken = endTime - startTime;
        System.out.println("Execute time for n = " + n + " is " + timeTaken + " milliseconds");
    }
    
}
