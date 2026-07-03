/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p2;

/**
 *
 * @author Taruc
 */
public class P2Q3 {
    public static void main(String[] args){
        String msg = "Hello World";
        
        int word = msg.indexOf("World");
        if(word != -1){
             System.out.println("Found World at index " + word );  
        }else{
            System.out.println("World not found ");
        }
    }
}
