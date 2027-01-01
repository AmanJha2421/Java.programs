import java.util.LinkedHashSet;
public class Linkedhashset {
    public static void main(String[] args) {
        LinkedHashSet<Integer> lm = new LinkedHashSet<>();
        lm.add(0);
        lm.add(1);
        lm.add(2);
        lm.add(3);
        lm.add(4);
        System.out.println(lm); // retains order of insertion 
    }
}
