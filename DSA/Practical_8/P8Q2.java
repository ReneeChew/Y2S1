/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practical8;

/**
 *
 * @author Taruc
 */
public class P8Q2 {
    public static void main(String[] args){
        // 1D array: Vectices
       String[] states = {
          "Hold State",
          "Ready State",
          "Running State",
          "Waiting State",
          "Finished",
          "Page Interrupt",
          "Disk I/O queue",
          "Printer I/O queue",
          "Other I/O queue"
       };
       // 2D array: Edges {from, to, label}   
       String[][] transitions = {
           {"Hold State", "Ready State", "Job Scheduler"},
           {"Ready State", "Running State", "Processor Scheduler"},
           {"Running State", "Finished", "Job Scheduler"},
           {"Running State", "Ready State", "Time Interrupt"},
           {"Running State", "Page Interrupt", " "},
           {"Running State", "Disk I/O queue", " "},
           {"Running State", "Printer I/O queue", " "},
           {"Running State", "Other I/O queue", " "},
           {"Page Interrupt", "Waiting State", " "},
           {"Disk I/O queue", "Waiting State", " "},
           {"Printer I/O queue", "Waiting State", " "},
           {"Other I/O queue", "Waiting State", " "},
           {"Waiting State", "Ready State", " "}
       };
       
       System.out.println("Process States: ");
       for(int i = 0; i < states.length; i++){
           System.out.println("State: " + states[i]);
       }
       
       System.out.println("\nTransitions: ");
       for(int i = 0; i < transitions.length; i++){
           String from = transitions[i][0];
           String to = transitions[i][1];
           String label = transitions[i][2];
           
           // if labe; is " ", replace it with "[no label]";
           if(label == " "){
               label = "[no label]";
           }
           
           System.out.println(from + " > " + to + " via " + label);
       }
    }
}
