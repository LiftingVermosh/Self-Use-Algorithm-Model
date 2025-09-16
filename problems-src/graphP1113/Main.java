package graphP1113;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.ArrayList;

public class Main {
	public static ArrayList<ArrayList<Integer>> graph = new ArrayList<ArrayList<Integer>>();
	public static int [] taskTime, dp;
	public static void main(String [] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int n = in.nextInt(),max=Integer.MIN_VALUE;
		taskTime = new int [n+1];
		dp = new int [n+1];
		for(int i=1;i<=n;++i) {
			graph.add(new ArrayList<Integer>());
			dp[i]=Integer.MIN_VALUE;
		}
		int task1 = in.nextInt();
		dp[task1] = taskTime[1] = in.nextInt();
		int awa=in.nextInt();
		for(int i=2;i<=n;++i) {
			int taskNum = in.nextInt();
			int needTime = in.nextInt();
			taskTime[taskNum]=needTime;
			int preNeedAccomplished =in.nextInt();
			while(preNeedAccomplished!=0) {
//				graph.get(preNeedAccomplished).add(taskNum);
				dp[taskNum]=Math.max(dp[taskNum], dp[preNeedAccomplished]);
				preNeedAccomplished =in.nextInt();
			}
			dp[taskNum]+=taskTime[taskNum];
			max=Math.max(max, dp[taskNum]);
		}
		for(int i:dp) {
			pw.print(i+" ");
		}
		pw.println(max);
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
