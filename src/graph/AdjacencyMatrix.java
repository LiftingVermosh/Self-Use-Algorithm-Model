package graph;

/**
 * 邻接矩阵实现的图
 */
public class AdjacencyMatrix {
    private int vertices;            // 顶点数量
    private int[][] adjMatrix;       // 邻接矩阵
    
    /**
     * 构造函数
     * @param vertices 顶点数量
     */
    public AdjacencyMatrix(int vertices) {
        this.vertices = vertices;
        this.adjMatrix = new int[vertices][vertices];
    }
    
    /**
     * 添加边
     * @param src 源顶点
     * @param dest 目标顶点
     */
    public void addEdge(int src, int dest) {
        if (src < 0 || src >= vertices || dest < 0 || dest >= vertices) {
            throw new IllegalArgumentException("顶点索引越界");
        }
        adjMatrix[src][dest] = 1;
        adjMatrix[dest][src] = 1; // 无向图对称
    }
    
    /**
     * 添加有向边
     * @param src 源顶点
     * @param dest 目标顶点
     */
    public void addDirectedEdge(int src, int dest) {
        if (src < 0 || src >= vertices || dest < 0 || dest >= vertices) {
            throw new IllegalArgumentException("顶点索引越界");
        }
        adjMatrix[src][dest] = 1;
    }
    
    /**
     * 添加带权边
     * @param src 源顶点
     * @param dest 目标顶点
     * @param weight 权重
     */
    public void addWeightedEdge(int src, int dest, int weight) {
        if (src < 0 || src >= vertices || dest < 0 || dest >= vertices) {
            throw new IllegalArgumentException("顶点索引越界");
        }
        adjMatrix[src][dest] = weight;
        adjMatrix[dest][src] = weight; // 无向图对称
    }
    
    /**
     * 广度优先搜索
     * @param startVertex 起始顶点
     */
    public void bfs(int startVertex) {
        if (startVertex < 0 || startVertex >= vertices) {
            throw new IllegalArgumentException("起始顶点越界");
        }
        
        boolean[] visited = new boolean[vertices];
        java.util.Queue<Integer> queue = new java.util.LinkedList<>();
        
        visited[startVertex] = true;
        queue.offer(startVertex);
        
        System.out.print("BFS遍历: ");
        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.print(current + " ");
            
            for (int i = 0; i < vertices; i++) {
                if (adjMatrix[current][i] > 0 && !visited[i]) {
                    visited[i] = true;
                    queue.offer(i);
                }
            }
        }
        System.out.println();
    }
    
    /**
     * 深度优先搜索
     * @param startVertex 起始顶点
     */
    public void dfs(int startVertex) {
        if (startVertex < 0 || startVertex >= vertices) {
            throw new IllegalArgumentException("起始顶点越界");
        }
        
        boolean[] visited = new boolean[vertices];
        System.out.print("DFS遍历: ");
        dfsRecursive(startVertex, visited);
        System.out.println();
    }
    
    private void dfsRecursive(int vertex, boolean[] visited) {
        visited[vertex] = true;
        System.out.print(vertex + " ");
        
        for (int i = 0; i < vertices; i++) {
            if (adjMatrix[vertex][i] > 0 && !visited[i]) {
                dfsRecursive(i, visited);
            }
        }
    }
    
    /**
     * 打印邻接矩阵
     */
    public void printMatrix() {
        System.out.println("邻接矩阵:");
        System.out.print("   ");
        for (int i = 0; i < vertices; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
        
        for (int i = 0; i < vertices; i++) {
            System.out.print(i + ": ");
            for (int j = 0; j < vertices; j++) {
                System.out.print(adjMatrix[i][j] + " ");
            }
            System.out.println();
        }
    }
    
    /**
     * 获取顶点数量
     * @return 顶点数量
     */
    public int getVertices() {
        return vertices;
    }
    
    /**
     * 检查两个顶点是否相邻
     * @param src 源顶点
     * @param dest 目标顶点
     * @return 如果相邻返回true
     */
    public boolean isAdjacent(int src, int dest) {
        return adjMatrix[src][dest] > 0;
    }
    
    /**
     * 获取边的权重
     * @param src 源顶点
     * @param dest 目标顶点
     * @return 权重值
     */
    public int getEdgeWeight(int src, int dest) {
        return adjMatrix[src][dest];
    }
}

