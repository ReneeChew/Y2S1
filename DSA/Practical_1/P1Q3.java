/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p1;

import java.util.Scanner;

/**
 *
 * @author renee
 */
public class P1Q3 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        System.out.print("Input six non-negative digits: ");
        int digits = input.nextInt();
        
        int n1 = digits / 100000 % 10;
        int n2 = digits / 10000 % 10;
        int n3 = digits / 1000 % 10; 
        int n4 = digits / 100 % 10;   
        int n5 = digits / 10 % 10;
        int n6 = digits % 10;
        
        System.out.print(n1 + " " + n2 + " " + n3 + " " + n4 + " " + n5 + " " + n6);
               
    }

}
