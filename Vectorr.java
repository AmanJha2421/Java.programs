import java.util.Vector;
public class Vectorr {
    public static void main(String[] args) {
        Vector<Integer> v = new Vector<>(10,2);
        v.add(1);
        v.add(2);
        v.add(3);
        v.add(4);
        v.add(5);
        v.add(5);
        v.add(5);
        v.add(5);
        v.add(5);
        // v.add(5);
        System.out.println(v.capacity());
        // v.addElement(55);
        // System.out.println(v.capacity());
        v.trimToSize();
        System.out.println(v.capacity());
        System.out.println(v);
        
    }
}
