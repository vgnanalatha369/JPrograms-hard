import java.util.Scanner;

public class RatInMaze {
    static int n;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        int[][] maze = new int[n][n];
        int[][] path = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                maze[i][j] = sc.nextInt();
            }
        }

        if (solve(maze, path, 0, 0)) {
            for (int[] row : path) {
                for (int x : row) {
                    System.out.print(x + " ");
                }
                System.out.println();
            }
        } else {
            System.out.println("No Path");
        }
    }

    static boolean solve(int[][] maze, int[][] path, int r, int c) {
        if (r == n - 1 && c == n - 1 && maze[r][c] == 1) {
            path[r][c] = 1;
            return true;
        }

        if (r >= n || c >= n || maze[r][c] == 0 ||
            path[r][c] == 1) {
            return false;
        }

        path[r][c] = 1;

        if (solve(maze, path, r + 1, c) ||
            solve(maze, path, r, c + 1)) {
            return true;
        }

        path[r][c] = 0;
        return false;
    }
}