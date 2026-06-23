/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p2;

import java.util.ArrayList;
import java.util.ListIterator;

/**
 *
 * @author renee
 */
public class P2Q2 {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<String>();
        names.add("John");
        names.add("George");
        names.add("Paul");
        names.add("Tom");
        names.add("Kate");

        ListIterator<String> lit = names.listIterator();
        
        System.out.println("Traversing the list in forward direction:");
        while(lit.hasNext()) {
            System.out.println(lit.next());
        }

        System.out.println("\nTraversing the list in backward direction:");
        while(lit.hasPrevious()) {
            System.out.println(lit.previous());
        }
    }

}
