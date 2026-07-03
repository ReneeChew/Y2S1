/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p2;

/**
 *
 * @author Taruc
 */
public class P2Q5 {
    public static void main(String[] args){
        System.out.println("Fibonacci Series for 10 numbers");
        int fibonacciSeriesLength = 10;
        
        // Create an array to act as our memoization cache
        int [] memoize = new int[fibonacciSeriesLength];
        
        // Fill it with the value "-1"
        for(int i = 0; i < fibonacciSeriesLength;i++){
            memoize[i] = -1;
        }
        for(int i = 0; i < fibonacciSeriesLength; i++){
            System.out.print(fibonacciNumber(i, memoize) + " , ");
        }
    }

    public static int fibonacciNumber(int n, int[] memo){
        // base cases
        if(n==0){
            return 0;
        }
        else if(n==1){
            return 1;
        }
        
        if(memo[n] != -1){
            return memo[n];
        }
        
        // IF not calculated, calculate it, save it tp cache and return
        memo[n] = fibonacciNumber(n-1, memo) + fibonacciNumber(n-2, memo);
        return memo[n];
    }
}
