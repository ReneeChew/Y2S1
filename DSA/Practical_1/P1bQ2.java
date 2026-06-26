/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p1b;

/**
 *
 * @author Taruc
 */
import java.util.Arrays;
public class P1bQ2 {
    public static void insertionSort(int[] list){
        int holePosition;
        int valueToInsert;
        for(int i = 1; i < list.length;i++){
            // select the value to be inserted
            valueToInsert = list[i];
            holePosition  = i;
            
            while((holePosition > 0) && (list[holePosition - 1] > valueToInsert)){
                list[holePosition] = list[holePosition - 1];
                holePosition = holePosition - 1;
            }
        // insert the number at hole position
        list[holePosition] = valueToInsert;
        }
    }
    
    public static void main(String[] args){
        int[] arr_list = {9, 14, 3, 2, 43, 11, 58, 22};
        
        System.out.println("Before Insertion Sort");
        for(int i: arr_list){
            System.out.print(i + " ");
        }
        insertionSort(arr_list);
        System.out.println("\nAfter Insertion Sort");
        for(int i: arr_list){
            System.out.print(i + " ");
        }
    }
}
