/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p2;

/**
 *
 * @author renee
 */
public class P2Q4 {
    public static void main(String[] args) {
        String input = "abcdef";
        
        // Create StringBuffer and reverse
        StringBuffer buffer = new StringBuffer(input);
        buffer.reverse();
        
        // Convert back to String
        String reversed = buffer.toString();
        
        System.out.println("String before reverse: " + input);
        System.out.println("String after reverse: " + reversed);
    }

}
