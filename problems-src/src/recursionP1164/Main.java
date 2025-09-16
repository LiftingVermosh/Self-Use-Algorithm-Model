package recursionP1164;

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
		int n=in.nextInt(),m=in.nextInt(),count=0;
		int [] price = new int [n+1];
		int [] dp = new int [10001];
		for(int i=1;i<=n;i++) {
			price[i]=in.nextInt();
		}
		for(int i=1;i<=n;++i) {
			for(int j=m;j>price[i];--j) {
				dp[j]+=dp[j-price[i]];
			}
			++dp[price[i]];
		}
		pw.println(dp[m]);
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
