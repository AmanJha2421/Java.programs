import java.util.*;
public class Hashset {
    public static void main(String[] args) {
        HashSet<Integer> h1 = new HashSet<>();
        h1.add(56);
        h1.add(78);
        h1.add(34);
        h1.add(19);
        h1.add(19);
        System.out.println(h1.add(18));
        System.out.println(h1.hashCode());
        System.out.println(h1);
    }
}
