import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String hexa = sc.next();
        int b = Integer.parseInt(hexa,25);
        System.out.println(b);
    }
}
