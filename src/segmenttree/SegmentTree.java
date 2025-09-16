package segmenttree;
/**
 * 线段树类，用于范围求和查询和点更新。
 */
public class SegmentTree {
    private int[] tree; // 存储线段树的数组
    private int n;      // 原始数组的长度

    /**
     * 构造函数：构建线段树。
     * @param nums 原始整数数组
     */
    public SegmentTree(int[] nums) {
        n = nums.length;
        tree = new int[4 * n]; // 分配4*n空间，确保足够存储
        buildTree(nums, 0, 0, n - 1); // 从根节点（索引0）开始构建
    }

    /**
     * 递归构建线段树。
     * @param nums 原始数组
     * @param node 当前节点在tree数组中的索引
     * @param start 当前节点代表的区间起始索引
     * @param end 当前节点代表的区间结束索引
     */
    private void buildTree(int[] nums, int node, int start, int end) {
        if (start == end) {
            // 叶子节点：直接存储数组元素
            tree[node] = nums[start];
        } else {
            int mid = (start + end) / 2;
            int leftChild = 2 * node + 1; // 左子节点索引
            int rightChild = 2 * node + 2; // 右子节点索引
            
            // 递归构建左子树和右子树
            buildTree(nums, leftChild, start, mid);
            buildTree(nums, rightChild, mid + 1, end);
            
            // 内部节点：存储左右子节点的和
            tree[node] = tree[leftChild] + tree[rightChild];
        }
    }

    /**
     * 更新数组中的某个元素。
     * @param index 要更新的索引
     * @param value 新值
     */
    public void update(int index, int value) {
        updateHelper(0, 0, n - 1, index, value);
    }

    /**
     * 递归辅助函数用于更新。
     * @param node 当前节点索引
     * @param start 当前区间起始
     * @param end 当前区间结束
     * @param index 要更新的索引
     * @param value 新值
     */
    private void updateHelper(int node, int start, int end, int index, int value) {
        if (start == end) {
            // 找到叶子节点，更新值
            tree[node] = value;
        } else {
            int mid = (start + end) / 2;
            int leftChild = 2 * node + 1;
            int rightChild = 2 * node + 2;
            
            if (index <= mid) {
                // 索引在左子树
                updateHelper(leftChild, start, mid, index, value);
            } else {
                // 索引在右子树
                updateHelper(rightChild, mid + 1, end, index, value);
            }
            
            // 回溯更新当前节点的值（聚合左右子节点）
            tree[node] = tree[leftChild] + tree[rightChild];
        }
    }

    /**
     * 查询范围 [l, r] 的和。
     * @param l 查询起始索引
     * @param r 查询结束索引
     * @return 范围求和结果
     */
    public int query(int l, int r) {
        return queryHelper(0, 0, n - 1, l, r);
    }

    /**
     * 递归辅助函数用于查询。
     * @param node 当前节点索引
     * @param start 当前区间起始
     * @param end 当前区间结束
     * @param l 查询起始
     * @param r 查询结束
     * @return 当前节点贡献的查询结果
     */
    private int queryHelper(int node, int start, int end, int l, int r) {
        if (r < start || end < l) {
            // 当前区间与查询区间无重叠，返回0（中性值对于求和）
            return 0;
        }
        if (l <= start && end <= r) {
            // 当前区间完全包含在查询区间内，直接返回节点值
            return tree[node];
        }
        
        // 部分重叠，递归查询左右子树
        int mid = (start + end) / 2;
        int leftSum = queryHelper(2 * node + 1, start, mid, l, r);
        int rightSum = queryHelper(2 * node + 2, mid + 1, end, l, r);
        return leftSum + rightSum;
    }
}
