import java.util.Scanner;

public class ArmstrongNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int start = sc.nextInt();
        int end = sc.nextInt();

        for (int i = start; i <= end; i++) {
            int num = i;
            int digits = String.valueOf(i).length();
            int sum = 0;

            while (num > 0) {
                int rem = num % 10;
                sum += (int) Math.pow(rem, digits);
                num /= 10;
            }

            if (sum == i) {
                System.out.print(i + " ");
            }
        }
    }
}