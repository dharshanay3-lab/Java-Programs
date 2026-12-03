import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String octal = sc.next();
        int b = Integer.parseInt(octal,9);
        System.out.println(b);
    }
}
