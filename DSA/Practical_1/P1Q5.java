/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p1;

import java.util.ArrayList;

/**
 *
 * @author renee
 */
public class P1Q5 {
    public static void main(String[] args){
        ArrayList<Integer> my_array = new ArrayList<Integer>();
        my_array.add(25);
        my_array.add(14);
        my_array.add(56);
        my_array.add(15);
        my_array.add(36);
        my_array.add(56);
        my_array.add(77);
        my_array.add(18);
        my_array.add(29);
        my_array.add(49);
        
        System.out.print("Original Array: " + my_array);
        my_array.remove(1);
        System.out.print("\nAfter removing the second element: " + my_array);

    }

}
