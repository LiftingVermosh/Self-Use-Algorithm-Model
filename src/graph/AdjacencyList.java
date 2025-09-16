package graph;

import java.util.*;

/**
 * 邻接表
 */
public class AdjacencyList {
    private int vertices;                    // 顶点数量
    private List<List<Integer>> adjList;     // 邻接表
    
    /**
     * 构造函数
     * @param vertices 顶点数量
     */
    public AdjacencyList(int vertices) {
        this.vertices = vertices;
        this.adjList = new ArrayList<>();
        
        for (int i = 0; i < vertices; i++) {
            adjList.add(new LinkedList<>());
        }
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
        adjList.get(src).add(dest);
        adjList.get(dest).add(src); // 无向图需要双向添加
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
        adjList.get(src).add(dest);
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
        Queue<Integer> queue = new LinkedList<>();
        
        visited[startVertex] = true;
        queue.offer(startVertex);
        
        System.out.print("BFS遍历: ");
        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.print(current + " ");
            
            for (int neighbor : adjList.get(current)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.offer(neighbor);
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
        
        for (int neighbor : adjList.get(vertex)) {
            if (!visited[neighbor]) {
                dfsRecursive(neighbor, visited);
            }
        }
    }
    
    /**
     * 打印图的邻接表
     */
    public void printGraph() {
        System.out.println("邻接表:");
        for (int i = 0; i < vertices; i++) {
            System.out.print("顶点 " + i + ": ");
            for (int neighbor : adjList.get(i)) {
                System.out.print(neighbor + " ");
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
     * 获取指定顶点的邻居列表
     * @param vertex 顶点索引
     * @return 邻居列表
     */
    public List<Integer> getNeighbors(int vertex) {
        return adjList.get(vertex);
    }
}
