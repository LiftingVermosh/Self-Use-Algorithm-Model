package graphP1807;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Queue;

public class Main {
	public static ArrayList<ArrayList<Edge>> graph = new ArrayList<ArrayList<Edge>>();
	public static void main(String [] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int n = in.nextInt(),m=in.nextInt();
		long [] dist = new long [n];
		
		for(int i=0;i<=n;++i) {
			graph.add(new ArrayList<Edge>());
		}
		
		for(int i=0;i<m;++i) {
			int u=in.nextInt(),v=in.nextInt(),w=-in.nextInt();
			graph.get(u).add(new Edge(v, w));
		}
		
		dist = spfa(1,n);
		
		pw.println(dist[n]);
		pw.println((dist[n]==Long.MAX_VALUE)?-1:-dist[n]);
		
		in.close();
		pw.flush();
	}
	
	public static long [] spfa(int s,int n) {
		long [] dist = new long [n+1];
//		int [] count = new int [n+1];
		Queue<Integer> queue = new ArrayDeque<Integer>();
		
		Arrays.fill(dist, Long.MAX_VALUE);
		dist[s]=0;
		queue.add(s);
		
		while(!queue.isEmpty()) {
			int u = queue.poll();
			
			ArrayList<Edge> curEdges = graph.get(u);
			
			for(Edge e:curEdges) {
				int v =e.forwardTo,w=e.weight;
				if(dist[u]+w<dist[v]) {
					dist[v] = dist[u]+w;
					queue.add(v);
//						++count[v];
//						if(count[v]>n) {
//							return null;
//						}
				}
			}
		}
		return dist;
	}
	
	public static class Edge{
		public int forwardTo,weight;
		
		public Edge(int v,int w) {
			this.forwardTo=v;
			this.weight=w;
		}
	}
	
	public static class Read{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StreamTokenizer tk = new StreamTokenizer(br);
		public int nextInt() throws IOException{
			tk.nextToken();
			return (int)tk.nval;
		}		
		public long nextLong() throws IOException{
			tk.nextToken();
			return (long)tk.nval;
		}
		public double nextDouble() throws IOException{
			tk.nextToken();
			return (double)tk.nval;
		}
		public void close() throws IOException{
			br.close();
		}
	}
}

//	Floyd O(n^3) TLE 
//
//for(int i=0;i<m;++i) {
//int u=in.nextInt(),v=in.nextInt(),w=in.nextInt();
//graph[u][v]=w;
//}
//for(int i=1;i<=n;++i) {
//for(int j=1;j<=n;++j) {
//	if(j==i) {
//		continue;
//	}
//	for(int k=1;k<=n;++k) {
//		if(k==j) {
//			continue;
//		}
//		if(graph[i][k]!=Integer.MIN_VALUE 
//				&& graph[k][j]!=Integer.MIN_VALUE) {
//			graph[i][j]=Math.max(graph[i][j], graph[i][k]+graph[k][j]);
//		}
//	}
//}
//}
//for (int i=1;i<=n;i++) {
//for (int j=1;j<=n;j++) {
//    res = Math.max(res, graph[i][j]);
//}
//}
//pw.println(res);