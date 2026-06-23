/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p2;

import java.util.HashMap;

/**
 *
 * @author renee
 */
public class P2Q5 {
    static HashMap<Integer, Integer> memo = new HashMap<Integer, Integer>();
    
    public static void main(String[] args) {
        System.out.println("Fibonacci Series for 10 numbers");
        int fibonacciSeriesLength = 10;
        
        for(int i = 0; i < fibonacciSeriesLength; i++) {
            System.out.print(fibonacciNumber(i) + ",");
        }
    }
    
    public static int fibonacciNumber(int n) {
        if(n == 0) {
            return 0;
        }
        else if(n == 1) {
            return 1;
        }
        
        if(memo.containsKey(n)) {
            return memo.get(n);
        }
        
        int result = fibonacciNumber(n-1) + fibonacciNumber(n-2);
        memo.put(n, result);
        
        return result;
    }
}



