package tree;

/**
 * 树状数组实现类
 * 处理前缀和和区间更新查询专用数据结构
 * 这玩意拿 ai 写的，实现写的题不多我没太搞懂
 */
public class FenwickTree {
    private int[] tree;     // 树状数组
    private int n;          // 数组大小
    
    /**
     * 构造函数
     * @param size 树状数组大小
     */
    public FenwickTree(int size) {
        this.n = size;
        this.tree = new int[n + 1]; // 索引从1开始
    }
    
    /**
     * 构造函数
     * @param arr 初始数组
     */
    public FenwickTree(int[] arr) {
        this.n = arr.length;
        this.tree = new int[n + 1];
        
        // 构建树状数组
        for (int i = 0; i < n; i++) {
            update(i, arr[i]);
        }
    }
    
    /**
     * 获取最低位1的位置
     * @param x 输入数字
     * @return 最低位1的位置
     */
    private int lowbit(int x) {
        return x & -x;
    }
    
    /**
     * 更新操作：在位置index增加value
     * @param index 索引位置（0-based）
     * @param value 增加的值
     */
    public void update(int index, int value) {
        // 转换为1-based索引
        int i = index + 1;
        while (i <= n) {
            tree[i] += value;
            i += lowbit(i);
        }
    }
    
    /**
     * 查询前缀和：从1到index的和
     * @param index 索引位置（0-based）
     * @return 前缀和
     */
    public int query(int index) {
        int sum = 0;
        // 转换为1-based索引
        int i = index + 1;
        while (i > 0) {
            sum += tree[i];
            i -= lowbit(i);
        }
        return sum;
    }
    
    /**
     * 查询区间和：从left到right的和
     * @param left 左边界（包含，0-based）
     * @param right 右边界（包含，0-based）
     * @return 区间和
     */
    public int rangeQuery(int left, int right) {
        if (left == 0) {
            return query(right);
        }
        return query(right) - query(left - 1);
    }
    
    /**
     * 获取数组大小
     * @return 数组大小
     */
    public int size() {
        return n;
    }
    
    /**
     * 清空树状数组
     */
    public void clear() {
        java.util.Arrays.fill(tree, 0);
    }
    
    /**
     * 打印树状数组（用于调试）
     */
    public void printTree() {
        System.out.print("树状数组: ");
        for (int i = 1; i <= n; i++) {
            System.out.print(tree[i] + " ");
        }
        System.out.println();
    }
}
