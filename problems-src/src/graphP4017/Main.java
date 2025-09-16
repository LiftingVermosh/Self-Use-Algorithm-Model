package graphP4017;
/*
 * 没啥好说的，邻接表+拓扑排序
 * 除了一点——生产者和终极消费者不唯一
 * WA了4，5次才想到这**的情况
 * 高中生物没学好的锅 
 */
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;

public class Main {
	public static final long mod = 80112002L;
	public static long [] dp;
	public static long res=0L;
	public static boolean [] hasAddInQueue;
	public static ArrayList<ArrayList<Integer>> graph = new ArrayList<ArrayList<Integer>>();
	public static int [] inDrgee,outDrgee;
	public static void main(String [] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int n=in.nextInt(),m=in.nextInt(),initProducer=-1;
		Queue<Integer> queue = new ArrayDeque<Integer>();
		inDrgee = new int [n+1];
		outDrgee = new int [n+1];
		dp = new long [n+1];
		
		for(int i=0;i<=n;++i) {
			graph.add(new ArrayList<Integer>());
			dp[i]=0;
		}
		
		for(int i=0;i<m;++i) {
			int v = in.nextInt(),w = in.nextInt();
			++inDrgee[w];
			++outDrgee[v];
			graph.get(v).add(w);
		}
		
		for(int i=1;i<=n;++i) {
			if(inDrgee[i]==0) {
				dp[i]=1;
				queue.add(i);
			}
//			if(outDrgee[i]==0) {
//				finalCustomer=i;
//			}
		}
		
		
		while(!queue.isEmpty()) {
			int cur = queue.poll();
			ArrayList<Integer> curList = graph.get(cur);
			for(int i:curList) {
				--inDrgee[i];
				dp[i]=(dp[i]+dp[cur])%mod;		
				if(inDrgee[i]==0) {
					queue.add(i);
				}	

			}
		}
		
		for(int i=1;i<=n;++i) {
			if(outDrgee[i]==0) {
				res=(res+dp[i])%mod;
			}
		}
		pw.println(res);
		in.close();
		pw.flush();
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
