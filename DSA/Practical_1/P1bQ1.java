/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package p1b;

import java.util.Arrays;
public class P1bQ1 {
    public static void bubbleSort(int[] list){
        boolean sorted = false;
        while(sorted == false){
            int num_swaps = 0;
            for(int i = 1; i < list.length; i++){
                if(list[i-1] > list[i]){
                   int tmp = list[i-1];
                   list[i-1] = list[i];
                   list[i] = tmp;
                   num_swaps += i;
                } 
            }
            if(num_swaps == 0){
                sorted = true;
            }
            else{
                sorted = false;
            }
        }
    }
    public static void main(String[] args) {
        int[] arr_list = {-2, 45, 0, 11, -9};
        
        System.out.println("Original Array: " + Arrays.toString(arr_list));
        bubbleSort(arr_list);
        System.out.println("Sorted Array: " + Arrays.toString(arr_list));
    }
}
