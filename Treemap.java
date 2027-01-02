import java.util.TreeMap;
public class Treemap {
    public static void main(String[] args) {
        TreeMap<String,Integer> tm = new TreeMap<>();
        tm.put("FI",5);
        tm.put("TH",3);
        tm.put("O",1);
        tm.put("Tw",2);
        tm.put("FO",4);
        tm.put("Z",0);
        tm.put("S",6);
        tm.put("S",0);
        System.out.println(tm.get("S"));
        System.out.println(tm);
        tm.remove("FI");
        System.out.println(tm);
        System.out.println(tm.containsKey("FO"));
        System.out.println(tm.containsValue(9));
        System.out.println(tm.ceilingEntry("R"));
        System.out.println(tm.ceilingKey("T"));
        System.out.println(tm);
        System.out.println(tm.ceilingEntry("B"));
        System.out.println(tm.descendingKeySet());
        System.out.println(tm.descendingMap());
        System.out.println(tm.entrySet());
        System.out.println(tm.firstEntry());
        System.out.println(tm.lastEntry());
        System.out.println(tm.values());
        System.out.println(tm.keySet());
    }
}
