/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p2;

/**
 *
 * @author Taruc
 */
public class P2Q4 {
    public static void main(String[] args){
        String str = "abcdef";
        
        // Create a Stringbuffer object where it will store
        // The orignial str value
        StringBuffer buffer = new StringBuffer(str);
        
        buffer.reverse();
        
        System.out.println("String before reverse: " + str);
        System.out.println("String after reverse: " + buffer.toString());
    }
}
