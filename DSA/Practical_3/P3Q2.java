/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p3;

/**
 *
 * @author Taruc
 */
public class P3Q2 {
    public static boolean linearSearch(int[] arr, int target){
        boolean found = false;
        
        // Loop through all elements
        for(int i = 0; i < arr.length; i++){
            if (arr[i] == target){
                found = true; // marks as found
            }
        }
        return found;
    }
    
    public static void main(String[]args){
        int[] smallArray = new int[100];
        int[] largeArray = new int[10000];
        
        // Filling up the arrays with index value
        for(int i = 0; i < smallArray.length;i++){
            smallArray[i] = i;
        }
        for(int i = 0; i < largeArray.length;i++){
            largeArray[i] = i;
        }
        
        int target = 9999;
        
        // smallArray search
        long startTime =  System.nanoTime();
        
        // perform the search
        boolean foungInSmall = linearSearch(smallArray, target);
        
        long endTime = System.nanoTime();
        long timeTaken = endTime - startTime;
        System.out.println("Time to search in small array (100 elements) : " + timeTaken + " ns");
        
        // largeArray search
        long startTime2 =  System.nanoTime();
        
        // perform the search
        boolean foungInLarge = linearSearch(largeArray, target);
        
        long endTime2 = System.nanoTime();
        long timeTaken2 = endTime2 - startTime2;
        System.out.println("Time to search in large array (10_000 elements) : " + timeTaken2 + " ns");
    }
}
