import java.util.*;
public class LinkedHashMap_and_HashTable {
    public static void main(String[] args) {
        LinkedHashMap<Integer,String> lm = new LinkedHashMap<>();
        lm.put(2,"a");
        lm.put(1,"s");
        lm.put(0,"d");
        lm.put(3,"f");
        lm.put(4,"g");
        System.out.println(lm);
        Hashtable<Integer,String> ht = new Hashtable<>();
        ht.put(100, "A");
        ht.put(5, "B");
        ht.put(50, "C");
        ht.put(2, "D");
        ht.put(75, "E");
        ht.put(10, "F");
        System.out.println(ht.toString());
        System.out.println(ht);
    }
}
