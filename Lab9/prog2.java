package Lab9;

// package java_lab.java_lab.lab9;
import java.util.*;

//cursor in java
//iterator(i) - used to traverse the collection
// hashnext() - returns true if there are more elements in the collection
// next() - returns the next element in the collection and moves the cursor to the next position
// remove() - removes the current element from the collection

public class prog2 {
    public static void main(String[] args) {
        ArrayList<Integer> l = new ArrayList<>();
        l.add(1);
        l.add(2);
        l.add(37);
        l.add(42);
        l.add(5);
        l.add(6);
        l.add(7);
        l.add(8);
        System.out.println(l);

        Iterator<Integer> i = l.iterator();
        while(i.hasNext()){
            int x = i.next();
            if(x%2==0){
                System.out.println(x);
            }
            else i.remove(); //remove odd elements
        }
        System.out.println(l);
    }
}