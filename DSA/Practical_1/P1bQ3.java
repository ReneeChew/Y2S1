/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p1b;

import java.util.Scanner;

/**
 *
 * @author Taruc
 */
public class P1bQ3 {
    public static void solve(int n, String start, String aux, String end){
        if(n == 1){
            System.out.println(start + " -> " + end);
        }
        else{
            solve(n - 1, start, end, aux);
            System.out.println(start + " -> " + end);
            solve(n - 1, aux, start, end);
        }
        
    }
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of discs: ");
        int discs = input.nextInt();
        solve(discs, "A", "B", "C");
        
    }
}
