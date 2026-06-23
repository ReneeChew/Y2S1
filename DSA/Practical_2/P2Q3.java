/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p2;

/**
 *
 * @author renee
 */
public class P2Q3 {
    public static void main(String[] args) {
        String text = "Hello World";
        String word = "World";
        
        int index = text.indexOf(word);
        
        if(index != -1) {
            System.out.println("Found World at index " + index);
        } else {
            System.out.println("Word not found");
        }
        
        PatternMatching();
    }

    private static void PatternMatching() {
        String text = "Hello World";
        String pattern = "World";
        
        int index = -1;
        
        for(int i = 0; i <= text.length() - pattern.length(); i++) {
            boolean match = true;
            
            for(int j = 0; j < pattern.length(); j++) {
                if(text.charAt(i + j) != pattern.charAt(j)) {
                    match = false;
                    break;
                }
            }
            
            if(match) {
                index = i;
                break;
            }
        }
        
        if(index != -1) {
            System.out.println("Found World at index " + index);
        } else {
            System.out.println("Word not found");
        }
    }
}
