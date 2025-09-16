package prefixAnddiffP8218;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;

public class Main {
	public static void main(String [] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int n =in.nextInt(),res=Integer.MIN_VALUE;
		int [][] martix = new int [n+1][n+1];
		int [][] sum = new int [n+1][n+1];
		int max=0;
		for(int i=1;i<=n;++i) {
			for(int j=1;j<=n;++j) {
				martix[i][j]=martix[i-1][j]+in.nextInt();
			}
		}
		for(int i=1;i<=n;++i) {
			for(int j=0;j<=i;++j) {
				int ans =0;
				for(int k=0;k<=n;++k) {
					int cur = martix[i][k]-martix[j][k];
					ans=ans<0?0:ans;
					ans+=cur;
					res=res<ans?ans:res;
				}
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
