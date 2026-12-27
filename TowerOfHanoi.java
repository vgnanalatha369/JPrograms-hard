import java.util.Scanner;

public class TowerOfHanoi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        solve(n, 'A', 'C', 'B');
    }

    static void solve(int n, char source, char destination, char auxiliary) {
        if (n == 1) {
            System.out.println(source + " -> " + destination);
            return;
        }

        solve(n - 1, source, auxiliary, destination);

        System.out.println(source + " -> " + destination);

        solve(n - 1, auxiliary, destination, source);
    }
}