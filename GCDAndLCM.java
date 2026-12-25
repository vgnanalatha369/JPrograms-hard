import java.util.Scanner;

public class GCDAndLCM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        int x = Math.abs(a);
        int y = Math.abs(b);

        while (y != 0) {
            int temp = y;
            y = x % y;
            x = temp;
        }

        int gcd = x;
        long lcm = (a == 0 || b == 0) ? 0 :
                   (long) Math.abs(a / gcd) * Math.abs(b);

        System.out.println("GCD = " + gcd);
        System.out.println("LCM = " + lcm);
    }
}