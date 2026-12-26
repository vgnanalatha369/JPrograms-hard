import java.util.Scanner;

public class MissingAndRepeating {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int[] freq = new int[n + 1];

        for (int x : arr) {
            freq[x]++;
        }

        for (int i = 1; i <= n; i++) {
            if (freq[i] == 0) {
                System.out.println("Missing = " + i);
            }

            if (freq[i] > 1) {
                System.out.println("Repeating = " + i);
            }
        }
    }
}