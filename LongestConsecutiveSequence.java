import java.util.Scanner;
import java.util.HashSet;

public class LongestConsecutiveSequence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            set.add(arr[i]);
        }

        int longest = 0;

        for (int x : set) {
            if (x == Integer.MIN_VALUE || !set.contains(x - 1)) {
                int current = x;
                int count = 1;

                while (current != Integer.MAX_VALUE &&
                       set.contains(current + 1)) {
                    current++;
                    count++;
                }

                longest = Math.max(longest, count);
            }
        }

        System.out.println(longest);
    }
}