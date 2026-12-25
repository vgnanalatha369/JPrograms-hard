import java.util.Scanner;

public class PairsWithGivenSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int start = sc.nextInt();
        int end = sc.nextInt();
        int target = sc.nextInt();

        for (int i = start; i <= end; i++) {
            for (int j = i + 1; j <= end; j++) {
                if (i + j == target) {
                    System.out.println(i + " " + j);
                }
            }
        }
    }
}