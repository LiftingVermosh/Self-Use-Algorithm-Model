package prefixAnddiffP3406;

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
        int n = in.nextInt(), m = in.nextInt();
        long[] citys = new long[n + 1]; // 用于存储每个城市的访问次数
        int[] visitOrder = new int[m];
        visitOrder[0] = in.nextInt();
        
        // 使用差分数组优化区间更新
        long[] diff = new long[n + 2]; // 差分数组，大小为 n+2，方便处理边界
        for (int i = 1; i < m; ++i) {
            visitOrder[i] = in.nextInt();
            int min = Math.min(visitOrder[i - 1], visitOrder[i]);
            int max = Math.max(visitOrder[i - 1], visitOrder[i]);
            diff[min]++;
            diff[max]--;
        }

        // 通过差分数组计算每个城市的访问次数
        int count = 0;
        for (int i = 1; i <= n; ++i) {
            count += diff[i];
            citys[i] = count;
        }

        long res = 0L;
        for (int i = 1; i < n; ++i) {
            int a = in.nextInt(), b = in.nextInt(), c = in.nextInt();
            res += Math.min(a * citys[i], b * citys[i] + c);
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
