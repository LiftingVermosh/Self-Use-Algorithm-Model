package prefixAnddiffP2004;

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
		int n=in.nextInt(),m=in.nextInt(),c=in.nextInt();
		int [][] martrix = new int [n+1][m+1];
		int [][] sum = new int [n+1][m+1];
		int res=0,px=0,py=0;
		for(int i=1;i<=n;++i) {
			for(int j=1;j<=m;++j) {
				martrix[i][j]=in.nextInt();
				sum[i][j]=martrix[i][j]+sum[i][j-1]+sum[i-1][j]-sum[i-1][j-1];
				if(i>=c && j>=c) {
					int cur = sum[i][j]+sum[i-c][j-c]-sum[i-c][j]-sum[i][j-c];
					if(res<cur) {
						res=cur;
						px=i-c+1;
						py=j-c+1;
					}
				}
			}
		}
		pw.println(px+" "+py);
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
