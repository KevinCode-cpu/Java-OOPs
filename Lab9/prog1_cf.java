package Lab9;

import java.util.*;

class Queue {
     LinkedList<Integer> Queue = new LinkedList<>();
        public void push(int x){
            Queue.addLast(x) ;
        }
     public void pop(){
        Queue.removeFirst() ;
     }
     public int front(){
        return Queue.getFirst() ;
     }
     public int back(){
        return Queue.getLast() ;
     }
}
public class prog1_cf {
    public static void main(String[] args) {
        ArrayList<Integer> l = new ArrayList<>();
        l.add(1);
        l.add(2);
        l.add(37);
        l.remove(1); //37 shift to index 1
        l.add(42);
        l.set(1,5);
        
        System.out.println(l.size());
        System.out.println(l);


        System.out.println("Linked List");
        LinkedList<Integer> ll = new LinkedList<>();
        ll.add(1);
        ll.add(2);
        ll.add(37);
        System.out.println(ll);

        ll.addFirst(5);
        ll.addLast(7);
        System.out.println(ll.getLast());
        System.out.println(ll);

        ll.removeFirst();
        System.out.println(ll);
        ll.removeLast();
        System.out.println(ll);


        LinkedList<Integer> stack = new LinkedList<>();

        // Push
        stack.addFirst(10);
        stack.addFirst(20);
        stack.addFirst(30);

        System.out.println(stack);

        // Peek
        System.out.println("Top: " + stack.getFirst());

        // Pop
        stack.removeFirst();

        System.out.println(stack);

        System.out.println("Queue"); 

        Queue q = new Queue() ;
        q.push(2) ;
        q.push(5) ;
        q.push(3) ;
        q.push(4) ;
        
        System.out.println("front element : " + q.front()) ;
        System.out.println("back element : " + q.back()) ;
        q.pop() ;
        System.out.println("front element : " + q.front()) ;

        HashSet<Integer> set = new HashSet<>(); // unordered, no duplicates
set.add(10);
set.add(20);
set.add(10); // ignored

System.out.println(set);

        TreeSet<Integer> ts = new TreeSet<>(); // ordered, no duplicates
ts.add(30);
ts.add(10);

System.out.println(ts); // sorted


HashMap<Integer, String> map = new HashMap<>(); // key-value pairs, no duplicates, unordered
map.put(1, "A");
map.put(2, "B");
map.put(3, "C");

System.out.println(map);

TreeMap<Integer, String> tm = new TreeMap<>(); // key-value pairs, no duplicates, sorted by key
tm.put(2, "B");
tm.put(1, "A");

System.out.println(tm); // sorted by key
    }
}