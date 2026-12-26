import java.util.Scanner;

public class SecondMostRepeatedWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] words = sc.nextLine().toLowerCase().split("\\s+");

        int first = 0;
        int second = 0;
        String result = "";

        for (int i = 0; i < words.length; i++) {
            int count = 0;

            for (int j = 0; j < words.length; j++) {
                if (words[i].equals(words[j])) {
                    count++;
                }
            }

            if (count > first) {
                second = first;
                first = count;
                result = "";
            } else if (count > second && count < first) {
                second = count;
                result = words[i];
            }
        }

        if (result.isEmpty()) {
            System.out.println("No second most repeated word");
        } else {
            System.out.println(result);
        }
    }
}