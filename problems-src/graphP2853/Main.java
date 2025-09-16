package graphP2853;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

public class Main {
	public static int [][] graph;
	public static int [] counts;
	public static Queue<Integer> queue = new ArrayDeque<Integer>();
	public static void main(String [] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int k=in.nextInt(),n=in.nextInt(),m=in.nextInt(),res=0;
		graph = new int [n+1][n+1];
		counts = new int [n+1];
		int [] starts = new int [k+1];
		for(int i=0;i<k;++i) {
			starts[i]=in.nextInt();
		}
		for(int i=0;i<m;++i) {
			int v=in.nextInt(),w=in.nextInt();
			graph[v][w]=1;
		}
		for(int i:starts) {
			queue.add(i);
			++counts[i];
			bfs(i);
		}
		for(int i:counts) {
			if(i==k) {
				++res;
			}
		}
		pw.println(res);
		in.close();
		pw.flush();
	}
	
	public static void bfs(int s) {
		boolean [] hasVisited = new boolean [graph.length];
		while(!queue.isEmpty()) {
			int cur=queue.poll();
			hasVisited[cur]=true;
			for(int i=1;i<graph.length;++i) {
				if(hasVisited[i]) {
					continue;
				}
				if(graph[cur][i]==1) {
					++counts[i];
					hasVisited[i]=true;
					queue.add(i);
				}
			}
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
