/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p6;

/**
 *
 * @author Taruc
 */
import java.util.Set;
import java.util.HashSet;
import java.util.Arrays;
public class P6Q3 {
    public static void main(String[] args){
        Set<String> set1 = new HashSet<>();
        Set<String> set2 = new HashSet<>();
        
        set1.addAll(Arrays.asList("red", "yellow", "green"));
        set2.addAll(Arrays.asList("red", "yellow", "blue"));
        
        // Q(i)
        Set<String> qi = new HashSet<>(set1);
        qi.addAll(set2);
        System.out.println(qi);
        
        // Q(ii) - add only one , set include more than one
        /*
        Set<String> qii = new HashSet<>(set1);
        qii.add(set2);
        System.out.println(qii);
        */
        
        // Q(iii)
        Set<String> qiii = new HashSet<>(set1);
        qiii.removeAll(set2);
        System.out.println(qiii);
        
        // Q(iv)
        Set<String> qiv = new HashSet<>(set1);
        qiv.remove(set2);
        System.out.println(qiv);
        
        // Q(v)
        Set<String> qv = new HashSet<>(set1);
        qv.retainAll(set2);
        System.out.println(qv);
        
        // Q(vi)
        Set<String> qvi = new HashSet<>(set1);
        qvi.clear();
        System.out.println(qvi);
        
    }
}
