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
public class P1Q2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Input an integer between 0 and 1000: ");
        int num = input.nextInt();
        
        int firstDigit = num % 10;
        int remainingNum = num / 10;
        int secondDigit = num % 10;
        int remainingNum2 = num / 10;
        int thirdDigit = num % 10;
        
        int sum = firstDigit + secondDigit + thirdDigit;
        
        System.out.print("The sum of all digits in " + num + " is " + sum );

    }

}
