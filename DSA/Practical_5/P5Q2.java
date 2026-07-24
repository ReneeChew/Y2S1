/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p5;

/**
 *
 * @author Taruc
 */
import java.util.Arrays;
import java.util.Comparator;
public class P5Q2 {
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
        
        // method A : Linear Search
        long startTime = System.nanoTime();
        Book maxPriceBook = books[0];
        for(int i =1; i < books.length; i++){
            if(books[i].price > maxPriceBook.price){
                maxPriceBook = books[i];
            }
        }
        
        long endTime = System.nanoTime();
        long timeTakenA = endTime - startTime;
        
        System.out.println("Method A (Linear Search): ");
        System.out.println("Most expensive book: " + maxPriceBook.id + " - RM" + maxPriceBook.price);
        System.out.println("Time Taken : " + timeTakenA + "ns");
        
        // method B : Sort & Pick Last
        startTime = System.nanoTime();
        Arrays.sort(books, Comparator.comparingDouble(b -> b.price));
        Book lastBook = books[books.length - 1];
        endTime = System.nanoTime();
        long timeTakenB = endTime - startTime;
        
        System.out.println("Method B (Sort & Pick Last): ");
        System.out.println("Most expensive book: " + lastBook.id + " - RM" + lastBook.price);
        System.out.println("Time Taken : " + timeTakenB + "ns");
        
        // Efficiency Comparison
        System.out.println("Time Complexity Analysis: ");
        System.out.println("Method A; O(n)");
        System.out.println("Method B: O(n log n)");
        System.out.println("\nConclusion: Method A is more efficient for small data sets");
    }
}
