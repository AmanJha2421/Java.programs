import java.util.*;
// import java.lang.reflect.Array;
public class Arraylist {
    public static void main(String[] args) {
        ArrayList<Integer> l1 = new ArrayList<>();
        ArrayList<Integer> l2 = new ArrayList<>(3);
        ArrayList<String> l3 = new ArrayList<>();
        l2.add(123);
        l2.add(453);
        l2.add(198);
        l1.add(5);
        l1.add(6);
        l1.add(7);
        l1.add(8);
        l1.add(9);
        l1.add(0);
        l1.add(0,10);
        l1.add(3,40);
        l2.addLast(98);
        // l2.clear();
        l1.addAll(0,l2);
        l3.add("Aman");
        l3.add("Aachal");
        l3.add("Fatima");
        l3.add("Ashu");
        l3.add("Anjali");

        // for(int i=0;i<l1.size();i++){
        // System.out.println(l1.get(i));
        // }
        l1.remove(0);
        // l1.remove(98);
        System.out.println(l1.clone());
        System.out.println(l2.clone());
        l3.remove(0);
        l3.remove("Ashu");
        System.out.println(l3.clone());
        System.out.println(l3.contains("Fatima"));
        l1.set(0,67);
        l1.addLast(70);
        System.out.println(l1.clone());

    }
}
