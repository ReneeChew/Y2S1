/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p1;

import java.util.Arrays;

/**
 *
 * @author renee
 */
public class P1Q4 {
    public static void main(String[] args) {
        int[] my_array = {25, 14, 56, 15, 36, 56, 77, 18, 29, 49};
        
        System.out.println("Original Array : " + Arrays.toString(my_array));
        
        // Remove the second element (value 14 at index 1)
        int removeIndex = 1;
        for (int i = removeIndex; i < my_array.length - 1; i++) {
            my_array[i] = my_array[i + 1];
        }
        // Set the last element to 0 or keep the original last value
        
        System.out.println("After removing the second element: " + Arrays.toString(my_array));
    }

}
