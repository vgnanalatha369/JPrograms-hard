import java.util.Scanner;

public class LongestSubstringWithoutRepeating {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        int left = 0;
        int max = 0;
        int[] last = new int[65536];

        for (int i = 0; i < last.length; i++) {
            last[i] = -1;
        }

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);

            if (last[ch] >= left) {
                left = last[ch] + 1;
            }

            last[ch] = right;
            max = Math.max(max, right - left + 1);
        }

        System.out.println(max);
    }
}