import java.util.TreeSet;
import java.util.LinkedList;
public class Treeset {
    public static void main(String[] args) {
        TreeSet<Integer> t = new TreeSet<>();
        LinkedList<Integer> l = new LinkedList<>();
        l.add(90);
        l.add(87);
        l.add(65);
        l.add(234);
        t.add(34);
        t.add(65);
        t.add(87);
        t.add(234);
        t.add(90);
        t.add(34); // dublicate item
        t.addAll(l);
        try {
            t.addFirst(99);
        } catch (Exception e) {
            // TODO: handle exception
        }
        System.out.println(t.ceiling(89));
        System.out.println(t.descendingSet());
        System.out.println(t.first());
        System.out.println(t.floor(66));
        System.out.println(t.headSet(90));
        System.out.println(t.headSet(90,true));
        System.out.println(t.higher(90));
        System.out.println(t.last());
        // t.remove();
        System.out.println(t.lower(90));
        // System.out.println(t.pollFirst());
        // System.out.println(t.pollLast());
        System.out.println(t.subSet(60, 239));
        System.out.println(t.tailSet(88));
        
        System.out.println(t); // Sorted in ascending order
    }
}
