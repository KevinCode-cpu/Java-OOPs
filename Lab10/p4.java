package Lab10;

import java.util.*;

public class p4 {
    public static void main(String[] args) {
        ArrayList<Integer> l = new ArrayList<>();
        l.add(1);
        l.add(2);
        l.add(37);
        for(int i=0; i<3; i++) {
            System.out.println(l.get(i));
        }
        
    }
}

//non generic version of ArrayList
    // class ArrayList{
    //     add(Object o);
    //     Object get(int index);
    // }

//generic version of ArrayList
    class ArrayList<T>{
        Object[] arr = new Object[10];
        int size = 0;

        // add element 
        void add(T val) {
            arr[size] = val;
            size = size + 1 ;
        }

        // get element
        T get(int index) {
            T val = (T) arr[index];
            return val;
        }
    }