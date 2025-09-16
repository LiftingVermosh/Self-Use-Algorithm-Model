package segmentTreeP3372;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        // 使用 PrintWriter 和 BufferedReader 提高输入输出效率
        PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
        Read in = new Read();
        int n = in.nextInt(), m = in.nextInt(); // 读取数组长度 n 和操作次数 m
        int[] nums = new int[n]; // 初始化数组
        for (int i = 0; i < n; ++i) {
            nums[i] = in.nextInt(); // 读取数组元素
        }
        SegmentTree tree = new SegmentTree(nums); // 创建线段树对象
        tree.build(0, 0, n - 1); // 初始化线段树，构建区间 [0, n-1] 的线段树
        while (m-- > 0) { // 按操作次数循环处理每个操作
            int opType = in.nextInt(); // 读取操作类型
            if (opType == 1) { // 如果是更新操作
                int l = in.nextInt() - 1; // 读取左边界（减1调整为0索引）
                int r = in.nextInt() - 1; // 读取右边界（减1调整为0索引）
                int val = in.nextInt(); // 读取更新值
                tree.update(0, l, r, val, 0, n - 1); // 调用线段树的更新方法
            } else if (opType == 2) { // 如果是查询操作
                int l = in.nextInt() - 1; // 读取左边界（减1调整为0索引）
                int r = in.nextInt() - 1; // 读取右边界（减1调整为0索引）
                pw.println(tree.query(0, l, r, 0, n - 1)); // 调用线段树的查询方法并输出结果
            }
        }
        in.close(); // 关闭输入流
        pw.flush(); // 刷新输出流
    }

    public static class SegmentTree {
        private int[] nums;
        private long[] trees;
        private long[] lazy;

        public SegmentTree(int[] nums) {
            this.nums = nums; 
            this.trees = new long[nums.length * 4];
            this.lazy = new long[nums.length * 4];
        }

        // 构建线段树
        public void build(int treeIndex, int left, int right) {
            if (left == right) {
                this.trees[treeIndex] = nums[left];
                return;
            }
            int mid = left + (right - left) / 2;
            build(treeIndex * 2 + 1, left, mid);
            build(treeIndex * 2 + 2, mid + 1, right);
            trees[treeIndex] = trees[treeIndex * 2 + 1] + trees[treeIndex * 2 + 2]; // 合并左右子树的值
        }

        // 查询区间和
        public long query(int treeIndex, int targetLeft, int targetRight, int left, int right) {
            // 处理当前节点的懒惰标记
            if (lazy[treeIndex] != 0) {
                trees[treeIndex] += (right - left + 1) * lazy[treeIndex];
                if (left != right) { 
                    lazy[treeIndex * 2 + 1] += lazy[treeIndex];
                    lazy[treeIndex * 2 + 2] += lazy[treeIndex];
                }
                lazy[treeIndex] = 0;
            }
            if (targetLeft > right || targetRight < left) {
                return 0;
            }
            if (targetLeft <= left && targetRight >= right) {
                return trees[treeIndex];
            }
            int mid = left + (right - left) / 2;
            long leftSum = query(treeIndex * 2 + 1, targetLeft, targetRight, left, mid); // 递归查询左子区间
            long rightSum = query(treeIndex * 2 + 2, targetLeft, targetRight, mid + 1, right); // 递归查询右子区间
            return leftSum + rightSum;
        }

        // 更新区间值
        public void update(int treeIndex, int targetLeft, int targetRight, int val, int left, int right) {
            // 处理当前节点的懒惰标记
            if (lazy[treeIndex] != 0) {
                trees[treeIndex] += (right - left + 1) * lazy[treeIndex]; 
                if (left != right) { 
                    lazy[treeIndex * 2 + 1] += lazy[treeIndex]; 
                    lazy[treeIndex * 2 + 2] += lazy[treeIndex]; 
                }
                lazy[treeIndex] = 0;
            }
            if (targetLeft > right || targetRight < left) {
                return; 
            }
            if (targetLeft <= left && targetRight >= right) {
                trees[treeIndex] += (right - left + 1) * val;
                if (left != right) { 
                    lazy[treeIndex * 2 + 1] += val; 
                    lazy[treeIndex * 2 + 2] += val; 
                }
                return; 
            }
            int mid = left + (right - left) / 2;
            update(treeIndex * 2 + 1, targetLeft, targetRight, val, left, mid); 
            update(treeIndex * 2 + 2, targetLeft, targetRight, val, mid + 1, right);
            trees[treeIndex] = trees[treeIndex * 2 + 1] + trees[treeIndex * 2 + 2];
        }
    }

    public static class Read {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer tk = new StreamTokenizer(br);

        public int nextInt() throws IOException {
            tk.nextToken(); // 读取下一个标记
            return (int) tk.nval; // 返回整数值
        }

        public long nextLong() throws IOException {
            tk.nextToken(); // 读取下一个标记
            return (long) tk.nval; // 返回长整数值
        }

        public double nextDouble() throws IOException {
            tk.nextToken(); // 读取下一个标记
            return (double) tk.nval; // 返回双精度浮点值
        }

        public void close() throws IOException {
            br.close(); // 关闭输入流
        }
    }
}