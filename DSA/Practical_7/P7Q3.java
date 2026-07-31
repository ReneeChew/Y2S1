/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p7;

/**
 *
 * @author Taruc
 */
class Node{
    int data;
    Node left, right;
    
    Node(int value){
        this.data = value;
        left = right = null;
    }
}

class BinaryTree{
    Node root;
    
    public void preorder(Node root){
        if(root != null){
            System.out.print(root.data + " ");
            preorder(root.left);
            preorder(root.right);
        }
    }
    
    public void inorder(Node root){
        if(root != null){
            inorder(root.left);
            System.out.print(root.data + " ");            
            inorder(root.right);
        }
    }
    
    public void postorder(Node root){
        if(root != null){
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.data + " ");            
            
        }
    }
}

public class P7Q3 {
    public static void main(String[]args){
        // Create a Binary Tree Object
        BinaryTree tree = new BinaryTree();
        
        tree.root = new Node(1);
        tree.root.left = new Node(2);
        tree.root.right = new Node(3);
        tree.root.left.left = new Node(4);
        tree.root.left.right = new Node(5);
        
        System.out.println("Binary Tree Traversal\n" + "-".repeat(30));
        System.out.println("Preorder: ");
        tree.preorder(tree.root);
        System.out.println("\nInorder: ");
        tree.inorder(tree.root);
        System.out.println("\nPostorder: ");
        tree.postorder(tree.root);
        
    }
}
