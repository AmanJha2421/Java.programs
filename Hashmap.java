import java.util.*;
public class Hashmap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rd = new Random();
        // HashMap<Integer,String> hm = new HashMap<>();
        // hm.put(1,"Aman");
        // hm.put(0,"Aachal");
        // hm.put(2,"Fatima");
        // hm.put(3,"Mehak");
        // hm.put(10,"Janvi");
        // System.out.println(hm);
        // System.out.println(hm.get(0));
        // System.out.println(hm.entrySet());
        // for(Integer key : hm.keySet()){
        //     System.out.print(key+" ");
        // }
        // System.out.println();
        // for(String Value : hm.values()){
        //     System.out.print(Value+" ");
        // }
        // System.out.println();
        // for(Map.Entry<Integer, String> e : hm.entrySet()){
        //     System.out.println(e.getKey()+" "+e.getValue());
        // }
        HashMap<Integer,String> rank = new HashMap<>();
        for(int i=0;i<4;i++){
            rank.put(rd.nextInt(1,5),sc.nextLine());
        }
        for(Map.Entry<Integer,String> e : rank.entrySet()){
            System.out.printf("%s got rank = %d\n",e.getValue(),e.getKey());
        }
    }
}
