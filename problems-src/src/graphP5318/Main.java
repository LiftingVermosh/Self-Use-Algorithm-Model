package graphP5318;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.*;

public class Main {
    public static DirectedGraph graph;
    public static int index = 0;
    public static int[] dfsRes, bfsRes;
    public static Queue<Integer> queue = new LinkedList<>();
    public static boolean[] hasVisited;

    public static void main(String[] args) throws IOException {
        PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
        Read in = new Read();
        int n = in.nextInt(), m = in.nextInt();
        graph = new DirectedGraph(n);
        dfsRes = new int[n];
        bfsRes = new int[n];
        hasVisited = new boolean[n + 1];

        for (int i = 0; i < m; i++) {
            int v = in.nextInt(), w = in.nextInt();
            graph.addEdge(v, w);
        }

        Arrays.fill(hasVisited, false);
        dfs(1);

        Arrays.fill(hasVisited, false);
        index = 0;
        queue.add(1);
        hasVisited[1] = true;
        bfs();

        // Output results
        for (int i : dfsRes) {
            if (i != 0) pw.print(i + " ");
        }
        pw.println();
        for (int i : bfsRes) {
            if (i != 0) pw.print(i + " ");
        }
        in.close();
        pw.flush();
    }

    public static void dfs(int curNodeVal) {
        hasVisited[curNodeVal] = true;
        dfsRes[index++] = curNodeVal;

        List<Integer> neighbors = new ArrayList<>(graph.adj.get(curNodeVal));
        Collections.sort(neighbors);

        for (int neighbor : neighbors) {
            if (!hasVisited[neighbor]) {
                dfs(neighbor);
            }
        }
    }

    public static void bfs() {
        while (!queue.isEmpty()) {
            int node = queue.poll();
            bfsRes[index++] = node;

            List<Integer> neighbors = new ArrayList<>(graph.adj.get(node));
            Collections.sort(neighbors);

            for (int neighbor : neighbors) {
                if (!hasVisited[neighbor]) {
                    queue.add(neighbor);
                    hasVisited[neighbor] = true;
                }
            }
        }
    }

    public static class DirectedGraph {
        public int n;
        public ArrayList<ArrayList<Integer>> adj; 

        public DirectedGraph(int n) {
            this.n = n;
            adj = new ArrayList<>();
            for (int i = 0; i <= n; i++) {
                adj.add(new ArrayList<>());
            }
        }

        public void addEdge(int v, int w) {
            adj.get(v).add(w);
        }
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


//	dfsRes = new int [n];
//	bfsRes = new int [n];
//	nodes = new Node[n+1];
//	hasVisited = new boolean [n+1]; 
//	for (int i = 0; i < m; i++) {
//	    int father = in.nextInt(), child = in.nextInt();
//	    if (nodes[father] == null) {
//	        nodes[father] = new Node(father);
//	    }
//	    if (nodes[child] == null) {
//	        nodes[child] = new Node(child);
//	    }
//	    if (nodes[father].next == null) {
//	        nodes[father].next = nodes[child];
//	    } else {
//	        Node p = nodes[father].next;
//	        while (p.rightNode != null) {
//	            p = p.rightNode;
//	        }
//	        p.rightNode = nodes[child];
//	    }
//	}
//	//for(int i=1;i<=n;++i) {
//	//	System.out.print(nodes[i].val+" ");
//	//}
//	queue.add(1);
//	dfs(nodes[1]);
//	Arrays.fill(hasVisited, false);
//	index=0;
//	bfs();
//	for(int i:dfsRes) {
//		pw.print(i+" ");
//	}
//	pw.println();
//	for(int i:bfsRes) {
//		pw.print(i+" ");
//	}
//	public static void dfs(Node root) {
//		hasVisited[root.val]=true;
//	    dfsRes[index++] = root.val; // 记录当前节点
//	    if (root.next != null && !hasVisited[root.next.val]) { // 遍历子节点
//	        dfs(root.next);
//	    }
//	    if (root.rightNode != null && !hasVisited[root.rightNode.val]) { // 遍历兄弟节点
//	        dfs(root.rightNode);
//	    }
//	}
//	
//	public static void bfs() {
//	    while (!queue.isEmpty()) {
//	        int curIndex = queue.poll();
//	        hasVisited[curIndex]=true;
//	        bfsRes[index++] = curIndex; // 记录当前节点
//	        Node curNode = nodes[curIndex];
//	        if (curNode.next != null && !hasVisited[curNode.next.val]) { // 如果有子节点
//	            Node child = curNode.next;
//	            while (child != null && !hasVisited[child.val]) { // 遍历所有子节点
//		            hasVisited[child.val]=true;
//	            	queue.add(child.val);
//	                child = child.rightNode;
//	            }
//	        }
//	    }
//	}

//	public static class Node{
//		public int val;
//		public Node next,rightNode;
//		public Node() {
//			
//		}
//		public Node(int val) {
//			this.val=val;
//			this.next=this.rightNode=null;
//		}
//		public Node(int val,Node next) {
//			this.val=val;
//			this.next=next;
//			this.rightNode=this;
//		}
//		public Node(int val,Node next,Node rightNode) {
//			this.val=val;
//			this.next=next;
//			this.rightNode=rightNode;
//		}
//		
//	}