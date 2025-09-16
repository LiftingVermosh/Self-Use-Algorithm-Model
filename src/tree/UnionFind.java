package tree;

/**
 * 并查集
 * 主要的就是查询合并的时候多传个参实现按秩合并路径压缩
 * 用于高效处理不相交集合的合并和查询操作
 */
public class UnionFind {
    private int[] parent;   // 父节点数组
    private int[] rank;     // 秩（用于按秩合并优化）
    private int count;      // 连通分量数量
    
    /**
     * 构造函数
     * @param n 元素数量
     */
    public UnionFind(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("元素数量必须大于0");
        }
        
        parent = new int[n];
        rank = new int[n];
        count = n;
        
        // 初始化每个元素的父节点为自己，秩为0
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 0;
        }
    }
    
    /**
     * 查找元素所在的集合 - 路径压缩优化
     * @param x 元素索引
     * @return 集合的代表元素
     */
    public int find(int x) {
        if (x < 0 || x >= parent.length) {
            throw new IllegalArgumentException("索引越界");
        }
        
        // 路径压缩：在查找过程中将节点直接连接到根节点
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
    
    /**
     * 合并两个元素所在的集合（按秩合并优化）
     * @param x 第一个元素
     * @param y 第二个元素
     * @return 如果合并成功返回true，如果两个元素已经在同一集合中返回false
     */
    public boolean union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);
        
        // 如果已经在同一集合中，不需要合并
        if (rootX == rootY) {
            return false;
        }
        
        // 按秩合并：将秩较小的树合并到秩较大的树下
        if (rank[rootX] < rank[rootY]) {
            parent[rootX] = rootY;
        } else if (rank[rootX] > rank[rootY]) {
            parent[rootY] = rootX;
        } else {
            // 秩相等时，任意选择一棵树作为根，并增加其秩
            parent[rootY] = rootX;
            rank[rootX]++;
        }
        
        count--; // 合并后连通分量减少
        return true;
    }
    
    /**
     * 检查两个元素是否在同一个集合中
     * @param x 第一个元素
     * @param y 第二个元素
     * @return 如果在同一集合中返回true，否则返回false
     */
    public boolean connected(int x, int y) {
        return find(x) == find(y);
    }
    
    /**
     * 获取连通分量的数量
     * @return 连通分量数量
     */
    public int getCount() {
        return count;
    }
    
    /**
     * 获取元素总数
     * @return 元素总数
     */
    public int size() {
        return parent.length;
    }
    
    /**
     * 重置
     */
    public void reset() {
        count = parent.length;
        for (int i = 0; i < parent.length; i++) {
            parent[i] = i;
            rank[i] = 0;
        }
    }
    
    /**
     * 获取所有连通分量的分组信息
     * @return 包含所有连通分量的列表
     */
    public java.util.List<java.util.List<Integer>> getComponents() {
        java.util.Map<Integer, java.util.List<Integer>> componentMap = new java.util.HashMap<>();
        
        for (int i = 0; i < parent.length; i++) {
            int root = find(i);
            componentMap.putIfAbsent(root, new java.util.ArrayList<>());
            componentMap.get(root).add(i);
        }
        
        return new java.util.ArrayList<>(componentMap.values());
    }
}

