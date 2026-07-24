/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package p6;

/**
 *
 * @author Taruc
 */
import java.util.Set;
import java.util.HashSet;
import java.util.Arrays;
public class P6Q1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        // Create empty HashSet 
        Set<Integer> set1 = new HashSet<>();
        Set<Integer> set2 = new HashSet<>();
        
        // Add elements into ser 1 one by one
        set1.add(1);
        set1.add(3);
        set1.add(2);
        set1.add(4);
        set1.add(8);
        set1.add(9);
        set1.add(0);
        
        set2.addAll(Arrays.asList(1,3,7,5,4,0,7,5));
        
        // Display the element in the Hashset
        System.out.println("Set 1 " + set1);
        System.out.println("Set 2 " + set2);
        
        // Find union
        Set <Integer> union = new HashSet<>(set1);
        union.addAll(set2);
        System.out.println("Union of the two Set " + union);
        
        // Find intersection 
        Set <Integer> intersection = new HashSet<>(set1);
        intersection.retainAll(set2);
        System.out.println("Intersection of the two set " + intersection);
        
        // Find Difference
        Set <Integer> difference = new HashSet<>(set1);
        difference.removeAll(set2);
        System.out.println("Intersection of the two set " + difference);
    }
    
    
}
