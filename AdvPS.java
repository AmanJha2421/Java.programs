import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;
import java.util.HashSet;
import java.time.*;
public class AdvPS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // ArrayList<String> l1 = new ArrayList<>();
        // for(int i=0;i<10;i++){
        //     l1.add(sc.next());
        // }
        // System.out.println("------------------\n------------------");
        // for(String e : l1){
        //     System.out.println(e);
        // }
        HashSet<Integer> hs = new HashSet<>();
        hs.add(45);
        hs.add(56);
        hs.add(87);
        hs.add(56);
        System.out.println(hs);

        Date D = new Date();
        System.out.println(D.getHours()+":"+D.getMinutes()+":"+D.getSeconds());
        Calendar cd = Calendar.getInstance();
        System.out.println(cd.get(Calendar.HOUR_OF_DAY)+":"+cd.get(Calendar.MINUTE)+":"+cd.get(Calendar.SECOND));
        LocalTime lt = LocalTime.now();
        // System.out.println(lt);
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("HH:mm:ss");
        System.out.println(lt.format(dtf));
    }
}
