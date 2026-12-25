import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateTimefrmatter {
    public static void main(String[] args) {
        LocalDateTime dt = LocalDateTime.now();
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/YYYY/MM / G / E");
        System.out.println(dt.format(dtf));
        DateTimeFormatter dtf2 = DateTimeFormatter.ISO_LOCAL_DATE;
        System.out.println(dt.format(dtf2));
    }
}
