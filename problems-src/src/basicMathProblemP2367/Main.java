package basicMathProblemP2367;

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
        int n = in.nextInt();
        int p = in.nextInt();
        int[] sum = new int[n + 1];
        int[] diff = new int[n + 2]; // 差分数组，多开一个空间方便处理边界

        // 初始化原数组
        for (int i = 1; i <= n; ++i) {
            sum[i] = in.nextInt();
            diff[i]=sum[i]-sum[i-1];
        }

        // 处理区间更新操作
        while (p-- > 0) {
            int x = in.nextInt();
            int y = in.nextInt();
            int v = in.nextInt();

            // 差分数组更新
            diff[x] += v;
            if (y + 1 <= n) {
                diff[y + 1] -= v;
            }
        }

        // 还原原数组并计算最小值
        int res = Integer.MAX_VALUE;
        for (int i = 1; i <= n; ++i) {
            // 还原原数组
            sum[i] = diff[i] + sum[i - 1];
            // 计算差值
            if (i > 1) {
                res = Math.min(res, sum[i]);
            }
        }

        pw.println(res);
        in.close();
        pw.flush();
    }

    public static class Read {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer tk = new StreamTokenizer(br);

        public int nextInt() throws IOException {
            tk.nextToken();
            return (int) tk.nval;
        }

        public long nextLong() throws IOException {
            tk.nextToken();
            return (long) tk.nval;
        }

        public double nextDouble() throws IOException {
            tk.nextToken();
            return (double) tk.nval;
        }

        public void close() throws IOException {
            br.close();
        }
    }
}
