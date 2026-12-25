import java.util.Date;
import java.util.TimeZone;
import java.util.Calendar;

public class Date_Time {
    public static void main(String[] args) {
        // System.out.println(System.currentTimeMillis());
        Date d = new Date();
        // System.out.println(d);
        // System.out.println(d.getTime());
        // System.out.println(d.getMonth());
        // System.out.println(d.getDate());
        Calendar cd = Calendar.getInstance();
        Calendar cd1 = Calendar.getInstance(TimeZone.getTimeZone("Asia/Singapore"));
        // System.out.println(cd);
        System.out.println(cd.getCalendarType());
        System.out.println(cd.getTimeZone());
        System.out.println(cd.getTimeZone().getID());
        System.out.println(cd1.getCalendarType());
        System.out.println(cd1.getTimeZone());
        System.out.println(cd1.getTimeZone().getID());
        System.out.println(cd.getTime());
        System.out.print(cd.get(Calendar.HOUR)+":");
        System.out.print(cd.get(Calendar.MINUTE)+":");
        System.out.println(cd.get(Calendar.SECOND));
        System.out.print(cd.get(Calendar.DATE)+"/");
        System.out.print(cd.get(Calendar.MONTH)+"/");
        System.out.print(cd.get(Calendar.YEAR));
        System.out.println(TimeZone.getDefault());
        System.out.println(TimeZone.getAvailableIDs());
    }
}
