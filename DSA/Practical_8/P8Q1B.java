/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practical8;

/**
 *
 * @author Taruc
 */
import java.util.List;
import java.util.ArrayList;

class Edge{
    int from, to;
    
    // parameterised constructor
    Edge(int from, int to){
        this.from = from;
        this.to = to;
    }
}
public class P8Q1B {
    public static void main(String[] args){
        List <Edge> edgeList = new ArrayList<>();
        
        edgeList.add(new Edge(0,1));
        edgeList.add(new Edge(0,2));
        edgeList.add(new Edge(0,3));
        edgeList.add(new Edge(0,4));
        edgeList.add(new Edge(1,2));
        edgeList.add(new Edge(1,3));
        edgeList.add(new Edge(1,4));
        edgeList.add(new Edge(2,3));
        edgeList.add(new Edge(2,4));
        edgeList.add(new Edge(3,4));
        edgeList.add(new Edge(3,5));
        
        System.out.println("Edges of the graph (using object): ");
        for(Edge edge : edgeList){
            System.out.println(edge.from + " to " +  edge.to);
        }

    }
}
