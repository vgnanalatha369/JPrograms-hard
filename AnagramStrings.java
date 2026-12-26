import java.util.Scanner;

public class AnagramStrings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String a = sc.nextLine().toLowerCase();
        String b = sc.nextLine().toLowerCase();

        if (a.length() != b.length()) {
            System.out.println("Not Anagram");
            return;
        }

        int[] freq = new int[26];

        for (int i = 0; i < a.length(); i++) {
            freq[a.charAt(i) - 'a']++;
            freq[b.charAt(i) - 'a']--;
        }

        boolean flag = true;

        for (int x : freq) {
            if (x != 0) {
                flag = false;
                break;
            }
        }

        System.out.println(flag ? "Anagram" : "Not Anagram");
    }
}