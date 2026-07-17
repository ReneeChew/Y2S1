/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practical4;

/**
 *
 * @author Taruc
 */
public class P4Q3 {
    public static void main(String[] args){
        int n = 10;
        for(int i = 0; i < n; i++){
            System.out.print("*");
        }
        
        int count = 0;
        for(int i = 0; i < n; i++){
            for(int j = 0;j < n;j++){
                System.out.print("*");
                count++;
            }
        }
        System.out.println("\n" + count + " stars");
        
        for(int k = 0; k < n; k++){
            for(int i = 0; i < n; i++){
                for(int j = 0;j < n;j++){
                    System.out.print("*");
                    count++;
                }
            }
        }
        System.out.println("\n" + count + " stars");
    }
}
