/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practical5;

import java.util.Scanner;

/**
 *
 * @author Taruc
 */
public class P5Q1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Book[] books = new Book[10];
        books[0] = new Book("B001", "Java Basics", 45);
        books[1] = new Book("B002", "Software Engineering Principles", 55);
        books[2] = new Book("B003", "Data Structure and Algorithms", 65);
        books[3] = new Book("B004", "Python", 40);
        books[4] = new Book("B005", "OOP", 60);
        books[5] = new Book("B006", "AI", 70);
        books[6] = new Book("B007", "Web Dev", 50);
        books[7] = new Book("B008", "DBMS", 47);
        books[8] = new Book("B009", "Networking", 51);
        books[9] = new Book("B010", "Cloud Computing", 75);
        
        // Create Scanner onject
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Book ID to search: ");
        String search = input.next();
        
        boolean found = false;
        int comparison = 0;
        int foundIndex = -1;
        
        // Linear Search
        for(int i = 0; i < books.length; i++){
            comparison++;
            
            if(books[i].id.equalsIgnoreCase(search)){
                found = true;
                foundIndex = i;
                break;
            }         
        }
        
        if(found){
            System.out.println("Book Found: " + books[foundIndex].title + " - RM" + books[foundIndex].price);
        }else{
            System.out.println("Book ID with " + search + " is not found");
        }
        
        System.out.println("Comparisons made: " + comparison);
        System.out.println("Time Complexity: ");
        System.out.println("Best case: Omega(1)");
        System.out.println("Worst case: O(n)");
        System.out.println("Average case: Theta(n)");
    }

}
