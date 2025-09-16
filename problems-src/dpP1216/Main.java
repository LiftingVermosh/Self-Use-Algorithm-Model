package dpP1216;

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
        int n = in.nextInt(); // 三角形的层数
        int l = n * (n + 1) / 2; // 三角形的总元素个数
        long max = Long.MIN_VALUE; // 用于存储最大路径和

        // 初始化数组
        int[] nums = new int[l + 1];
        long[] res = new long[l + 1];

        // 输入三角形的每一层
        for (int i = 1; i <= l; ++i) {
            nums[i] = in.nextInt();
        }

        // 初始化第一层
        res[1] = nums[1];
        max = Math.max(max, res[1]);
        // 动态规划计算最大路径和
        for (int i = 2; i <= l; ++i) {
            int level = (int) Math.ceil((Math.sqrt(1 + 8 * i) - 1) / 2); // 当前元素所在的层数
            int pos = i - (level * (level - 1) / 2); // 当前元素在当前层的位置

            // 处理边界情况
            if (pos == 1) { // 第一列
                res[i] = res[i - level + 1] + nums[i];
            } else if (pos == level) { // 最后一列
                res[i] = res[i - level] + nums[i];
            } else { // 中间列
                res[i] = Math.max(res[i - level], res[i - level + 1]) + nums[i];
            }

            // 更新最大路径和
            if (level == n) { // 如果是最后一层
                max = Math.max(max, res[i]);
            }
        }

        // 输出结果
        pw.println(max);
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
