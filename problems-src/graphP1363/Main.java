package graphP1363;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.*;

public class Main {
    public static int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}}; // 上下左右

    public static void main(String[] args) throws IOException {
        PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
        Scanner in = new Scanner(System.in);

        while (in.hasNextLine()) {
            String curLine = in.nextLine();
            if (curLine.equals("")) {
                break; // 跳过空行
            }

            String[] s = curLine.split(" ");
            int n = Integer.parseInt(s[0]), m = Integer.parseInt(s[1]);
            char[][] graph = new char[n][m];
            int sx = -1, sy = -1;

            for (int i = 0; i < n; ++i) {
                String str = in.nextLine();
                graph[i] = str.toCharArray();
                if (str.contains("S")) {
                    sx = str.indexOf("S");
                    sy = i;
                }
            }

            if (sx == -1 || sy == -1) {
                pw.println("No"); // 没有起点
                continue;
            }

            pw.println(canEscape(graph, sx, sy, n, m)?"Yes":"No");
        }
        in.close();
        pw.flush();
    }

    public static boolean canEscape(char[][] graph, int sx, int sy, int n, int m) {
        // 使用 BFS 搜索
        Queue<int[]> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        queue.offer(new int[]{sx, sy, 0, 0}); // (x, y, dx, dy)
        visited.add(sx + "," + sy + ",0,0");

        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            int x = current[0], y = current[1], dx = current[2], dy = current[3];

            for (int[] dir : directions) {
                int nx = x + dir[0], ny = y + dir[1];
                int ndx = dx + dir[0], ndy = dy + dir[1];

                // 检查是否超出基础矩阵范围
                nx = (nx + m) % m;
                ny = (ny + n) % n;

                // 如果遇到墙，跳过
                if (graph[ny][nx] == '#') {
                    continue;
                }

                // 检查是否形成周期性路径
                if (nx == sx && ny == sy && (ndx != 0 || ndy != 0)) {
                    return true;
                }

                String state = nx + "," + ny + "," + ndx + "," + ndy;
                if (!visited.contains(state)) {
                    visited.add(state);
                    queue.offer(new int[]{nx, ny, ndx, ndy});
                }
            }
        }

        return false;
    }
}
//import java.io.IOException;
//import java.io.OutputStreamWriter;
//import java.io.PrintWriter;
//import java.util.Scanner;
//
//public class Main {
//    public static boolean[][] reachableForS;
//    public static boolean inTheFirstGraph;
//    public static int[][] Actions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
//
//    public static void main(String[] args) throws IOException {
//        PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
//        Scanner in = new Scanner(System.in);
//
//        while (in.hasNextLine()) {
//            String curLine = in.nextLine();
//            if (curLine.equals("")) {
//                break; // 跳过空行
//            }
//
//            String[] s = curLine.split(" ");
//            int n = Integer.parseInt(s[0]), m = Integer.parseInt(s[1]);
//            char[][] graph = new char[n][m];
//            reachableForS = new boolean[n][m];
//            inTheFirstGraph = true;
//            int sx = -1, sy = -1;
//
//            for (int i = 0; i < n; ++i) {
//                String str = in.nextLine();
//                if (str.contains("S")) {
//                    sx = str.indexOf("S");
//                    sy = i;
//                }
//                graph[i] = str.toCharArray();
//            }
//
//            if (sx == -1 || sy == -1) {
//                pw.println("No"); // 没有起点
//                continue;
//            }
//
//            reachableForS[sy][sx] = true;
//            pw.println(dfs(graph, sx, sy, m, n, sx, sy));
//        }
//        in.close();
//        pw.flush();
//    }
//
//    public static String dfs(char[][] graph, int sx, int sy, int xl, int yl, int currentX, int currentY) {
//        for (int[] a : Actions) {
//            int nx = (sx + a[0] + xl) % xl, ny = (sy + a[1] + yl) % yl;
//            currentX += a[0];
//            currentY += a[1];
//
//            if (graph[ny][nx] == '#') {
//                currentX -= a[0];
//                currentY -= a[1];
//                continue;
//            }
//
//            boolean oldState = inTheFirstGraph;
//            if ((currentX < 0 || currentX >= xl) || (currentY < 0 || currentY >= yl)) {
//                inTheFirstGraph = false;
//            }
//
//            if (reachableForS[ny][nx]) {
//                if (!inTheFirstGraph) {
//                    return "Yes";
//                } else {
//                    currentX -= a[0];
//                    currentY -= a[1];
//                    inTheFirstGraph = oldState;
//                    continue;
//                }
//            }
//
//            reachableForS[ny][nx] = true;
//            String result = dfs(graph, nx, ny, xl, yl, currentX, currentY);
//            if ("Yes".equals(result)) {
//                return "Yes";
//            }
//
//            currentX -= a[0];
//            currentY -= a[1];
//            inTheFirstGraph = oldState;
//        }
//        return "No";
//    }
//}