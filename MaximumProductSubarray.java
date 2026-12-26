import java.util.Scanner;

public class MaximumProductSubarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        long max = arr[0];
        long min = arr[0];
        long result = arr[0];

        for (int i = 1; i < n; i++) {
            if (arr[i] < 0) {
                long temp = max;
                max = min;
                min = temp;
            }

            max = Math.max(arr[i], max * arr[i]);
            min = Math.min(arr[i], min * arr[i]);

            result = Math.max(result, max);
        }

        System.out.println(result);
    }
}