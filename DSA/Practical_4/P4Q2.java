/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practical4;

/**
 *
 * @author Taruc
 */
public class P4Q2 {
    public static void main(String[] args){
        int iteration = 0;
        int count = 1;
        while(count < 30){
            count = count * 2;
            System.out.println("Iteration: " + iteration + ", count: " + count);
            iteration++;
        }
        System.out.println("No of iteration is " + iteration + "\n");
        
        iteration = 0;
        count = 15;
        while(count < 30){
            count = count * 3;
            System.out.println("Iteration: " + iteration + ", count: " + count);
            iteration++;
        }
        System.out.println("No of iteration is " + iteration);
    }
}
