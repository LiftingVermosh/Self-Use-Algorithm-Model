package searchP1596;

import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static int n, m, res;
    public static char[][] farm;
    public static boolean[][] hasInclude;
    public static final int[][] Actions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}, {1, 1}, {1, -1}, {-1, 1}, {-1, -1}};

    public static void main(String[] args) {
        PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
        Scanner in = new Scanner(System.in);
        n = in.nextInt();
        m = in.nextInt();
        in.nextLine();
        farm = new char[n][m];
        hasInclude = new boolean[n][m];
        for (int i = 0; i < n; ++i) {
            farm[i] = in.nextLine().toCharArray();
            Arrays.fill(hasInclude[i], false);
        }
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < m; ++j) {
                if (farm[i][j]=='.' || hasInclude[i][j]) {
                    continue;
                }
                res++;
                dfs(i,j);
            }
        }
        pw.println(res);
        in.close();
        pw.flush();
    }

    public static void dfs(int x, int y) {
        for (int[] a : Actions) {
            int nx = x + a[0], ny = y + a[1];
            if (nx<0 || ny<0 || nx>=n || ny>=m || farm[nx][ny]=='.' || hasInclude[nx][ny]) {
                continue;
            }
            hasInclude[nx][ny] = true;
            dfs(nx, ny);
        }
    }
}