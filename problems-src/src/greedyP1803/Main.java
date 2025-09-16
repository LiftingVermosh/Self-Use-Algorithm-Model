package greedyP1803;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.Arrays;

public class Main {
	public static void main(String[] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int n =in.nextInt(),res=1,cur=0;
		int [][] race = new int [n][2];
		for(int i=0;i<n;++i) {
			race[i][0]=in.nextInt();
			race[i][1]=in.nextInt();
		}
		Arrays.sort(race,(int[] o1 ,int[] o2)->{
			if(o1[1]-o2[1]!=0) {
				return o1[1]-o2[1];
			}else {
				return o1[0]-o2[0];
			}
		});
		cur=race[0][1];
		for(int i=0;i<n;++i) {
			if(race[i][0]<cur) {
				continue;
			}else {
				++res;
				cur=race[i][1];
			}
		}
		pw.println(res);
		in.close();
		pw.flush();
	}
	public static class Read{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StreamTokenizer tk = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
		public int nextInt() throws IOException{
			tk.nextToken();
			return (int)tk.nval;
		}
		public long nextLong() throws IOException{
			tk.nextToken();
			return (long)tk.nval;
		}
	    public double nextDouble() throws IOException {
	        tk.nextToken();
	        return (double) tk.nval;
	    }
	    public void close() throws IOException {
	    	br.close();
	    }
	}
}
/*
 		int [] dp = new int [race[n-1][1]+1];
		dp[0]=0;
		for(int i=0;i<n;++i) {
			for(int j=1;j<=race[i][0];++j) {
				dp[race[i][0]]=Math.max(dp[j], dp[race[i][0]]);
			}
			for(int j=race[i][0];j<race[i][1];++j) {
				dp[race[i][1]]=Math.max(dp[j], dp[race[i][0]]+1);
			}
			res=Math.max(dp[race[i][1]], res);
		}
		pw.print(res);
*/
