/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package p2;

import java.util.Iterator;
import java.util.Vector;

/**
 *
 * @author renee
 */
public class P2Q1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Vector<String> fruits = new Vector<String>();

        fruits.add("Mango");
        fruits.add("Orange");
        fruits.add("Apple");
        fruits.add("Grapes");
        fruits.add("Kiwi");

        Iterator<String> it = fruits.iterator();

        System.out.println("Vector elements are:");
        while(it.hasNext()) {
            System.out.println(it.next());
        }

    }
    
}
