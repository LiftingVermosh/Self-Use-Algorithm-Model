package basicMathProblemP2822;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;

public class Main {
	public static final int MAXLENGTH=(int)2e3+2;
	public static void main(String [] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int [][] triangle = new int [MAXLENGTH][MAXLENGTH];
		int [][] res = new int [MAXLENGTH][MAXLENGTH];
		triangle[0][0]=1;
		int t = in.nextInt();
		int k = in.nextInt();
		for(int i=1;i<MAXLENGTH-1;++i) {
			triangle[i][0]=1;
			for(int j=1;j<=i;++j) {
				triangle[i][j]=(triangle[i-1][j-1]%k+triangle[i-1][j]%k)%k;
				res[i][j]=res[i][j-1]+res[i-1][j]-res[i-1][j-1]+((triangle[i][j]==0)?1:0);
			}
			res[i][i+1]=res[i][i];
		}
		for(int i=0;i<10;++i) {
			for(int j=0;j<=i;++j) {
				pw.print(triangle[i][j]+" ");
			}
			pw.println();
		}
		for(int i=1;i<10;++i) {
			for(int j=1;j<=i;++j) {
				pw.print(res[i][j]+" ");
			}
			pw.println();
		}
		while(t-->0) {
			int n=in.nextInt(),m=in.nextInt();
			if(m>n) {
				m=n;
			}
			pw.println(res[n][m]);
		}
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