/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p7;

/**
 *
 * @author Taruc
 */
// Node class
class Node{
    int data;
    Node next;
    
    // parameterized constructor
    Node(int data){
        this.data = data; // this. data store to current instance of data
        this.next = null;
    }
}

// Linked list class 
class Linkedlist{
    Node head;
    
    // add new node
    public void add(int data){
        Node newNode = new Node(data);
        
        if(head == null){
            head = newNode;
        }else{
            Node currentNode = head;
            while(currentNode.next != null){
                currentNode = currentNode.next;
            }
            currentNode.next = newNode;
        }
    }
    
    public void display(){
        if(head == null){
            System.out.println("The linked list is empty");
        }
        Node currentNode = head;
        System.out.println("LinkedList element: ");
        while(currentNode != null){
            System.out.print(currentNode.data + " ");
            currentNode = currentNode.next;
        }
    }
    
}
public class P7Q2 {
    public static void main(String[] args){
        
    }
}
