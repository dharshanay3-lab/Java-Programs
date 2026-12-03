import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
public class Main {
    public static void main(String[] args) {
        LocalTime t = LocalTime.now();
        System.out.println(t.format(DateTimeFormatter.ofPattern("HH:mm:ss")));
    }
}
        
