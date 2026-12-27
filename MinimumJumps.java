import java.util.Scanner;

public class MinimumJumps {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        if (n <= 1) {
            System.out.println(0);
            return;
        }

        int jumps = 0;
        int farthest = 0;
        int end = 0;

        for (int i = 0; i < n - 1; i++) {
            farthest = Math.max(farthest, i + arr[i]);

            if (i == end) {
                if (farthest == end) {
                    System.out.println(-1);
                    return;
                }

                jumps++;
                end = farthest;

                if (end >= n - 1) {
                    break;
                }
            }
        }

        System.out.println(jumps);
    }
}