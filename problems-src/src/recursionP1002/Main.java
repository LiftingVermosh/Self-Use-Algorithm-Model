package recursionP1002;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;

public class Main {
	public static void main(String[] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int n = in.nextInt(),m=in.nextInt(),n0=in.nextInt()+2,m0=in.nextInt()+2;
		long [][] dp = new long [n+5][m+5];
		dp[n0][m0]=-1;
		dp[n0-2][m0-1]=-1;
		dp[n0-2][m0+1]=-1;
		dp[n0+2][m0-1]=-1;
		dp[n0+2][m0+1]=-1;
		dp[n0-1][m0-2]=-1;
		dp[n0-1][m0+2]=-1;
		dp[n0+1][m0-2]=-1;
		dp[n0+1][m0+2]=-1;
		for(int i=0;i<n+4;++i) {
			if(dp[i][2]==-1) {
				break;
			}
			dp[i][2]=1;
		}
		for(int i=0;i<m+4;++i) {
			if(dp[2][i]==-1) {
				break;
			}
			dp[2][i]=1;
		}
		for(int i=3;i<=n+2;++i) {
			for(int j=3;j<=m+2;++j) {
				if(dp[i][j]==-1) {
					continue;
				}
				if(dp[i-1][j]!=-1) {
					dp[i][j]+=dp[i-1][j];
				}
				if(dp[i][j-1]!=-1) {
					dp[i][j]+=dp[i][j-1];
				}
			}
		}
//		for(int i=0;i<n+5;++i) {
//			for(int j=0;j<m+5;++j) {
//				pw.print(String.format("%2d",dp[i][j])+" ");
//			}
//			pw.println();
//		}
		pw.println(dp[n+2][m+2]);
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