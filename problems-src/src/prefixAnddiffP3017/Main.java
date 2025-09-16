package prefixAnddiffP3017;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
        Read in = new Read();
        int n = in.nextInt(), m = in.nextInt(), a = in.nextInt(), b = in.nextInt();
        int[][] cake = new int[n][m];
        int minSum = Integer.MAX_VALUE, maxSum = 0;

        // 输入矩阵并计算每行的最小和最大可能值
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < m; ++j) {
                cake[i][j] = in.nextInt();
                if (i == 0 && j == 0) {
                    minSum = cake[i][j];
                }
                minSum = Math.min(minSum, cake[i][j]);
                maxSum += cake[i][j];
            }
        }

        // 二分查找最大化的最小值
        int result = -1;
        while (minSum <= maxSum) {
            int mid = minSum + (maxSum - minSum) / 2;
            if (canPartition(cake, n, m, a, b, mid)) {
                result = mid;
                minSum = mid + 1; // 尝试更大的值
            } else {
                maxSum = mid - 1; // 尝试更小的值
            }
        }

        pw.println(result);
        in.close();
        pw.flush();
    }

    // 判断是否可以将矩阵划分为 a 行，每行 b 块，使得每块的和 >= target
    public static boolean canPartition(int[][] cake, int n, int m, int a, int b, int target) {
        int rowCount = 0, blockCount = 0, currentSum = 0;

        // 遍历矩阵，尝试划分
        for (int i = 0; i < n; ++i) {
            blockCount = 0; // 每行重新开始划分块
            currentSum = 0;

            for (int j = 0; j < m; ++j) {
                currentSum += cake[i][j];
                if (currentSum >= target) {
                    blockCount++;
                    currentSum = 0; // 重置当前块的和
                }
            }

            if (blockCount >= b) {
                rowCount++;
            }
        }

        return rowCount >= a;
    }

    public static class Read {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer tk = new StreamTokenizer(br);

        public int nextInt() throws IOException {
            tk.nextToken();
            return (int) tk.nval;
        }

        public void close() throws IOException {
            br.close();
        }
    }
}