import java.util.*;
public class Linkedlist {
    public static void main(String[] args) {
        LinkedList<Integer> l1 = new LinkedList<>();
        l1.add(5);
        l1.add(6);
        l1.add(7);
        l1.add(8);
        l1.add(9);
        l1.add(0);
        l1.offer(50);
        System.out.println(l1);
        System.out.println(l1.element());
        System.out.println(l1.poll());
        System.out.println(l1);
        System.out.println(l1.reversed());
        
    }
}
