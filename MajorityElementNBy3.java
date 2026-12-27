import java.util.Scanner;

public class MajorityElementNBy3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int a = 0, b = 1;
        int count1 = 0, count2 = 0;

        for (int x : arr) {
            if (x == a) {
                count1++;
            } else if (x == b) {
                count2++;
            } else if (count1 == 0) {
                a = x;
                count1 = 1;
            } else if (count2 == 0) {
                b = x;
                count2 = 1;
            } else {
                count1--;
                count2--;
            }
        }

        count1 = 0;
        count2 = 0;

        for (int x : arr) {
            if (x == a) count1++;
            else if (x == b) count2++;
        }

        if (count1 > n / 3) System.out.print(a + " ");
        if (count2 > n / 3) System.out.print(b + " ");
    }
}