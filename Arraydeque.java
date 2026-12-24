import java.util.*;
public class Arraydeque {
    public static void main(String[] args) {
        ArrayDeque<Integer> a1 = new ArrayDeque<>();
        a1.add(34);
        a1.add(45);
        a1.add(78);
        System.out.println(a1);
        System.out.println(a1.peek());
        System.out.println(a1.poll());
        System.out.println(a1.pop());
        System.out.println(a1);
    }
}
