/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practical8;

/**
 *
 * @author Taruc
 */
public class P8Q1A {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Use 2D array to store edges
        // Each edge is represented as a pair of vertices (from, to)
        int[][] edges = {
            {0,1},{0,2},{0,3},{0,4},{0,5},
            {1,2},{1,3},{1,4},
            {2,3},{2,4},
            {3,4},{3,5}
        };
        System.out.println("Edges of the graph:");
        // Edges from 0 to 1;
        // {0,1} edges[0][0] , edges[0][1]
        for(int i = 0; i < edges.length; i++){
            System.out.println("Edges from " + edges[i][0] + " to " + edges[i][1]);
            
        }
    }
    
}
