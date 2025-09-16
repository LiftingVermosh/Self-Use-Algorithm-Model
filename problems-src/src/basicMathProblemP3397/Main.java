package basicMathProblemP3397;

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
		int n = in.nextInt(),m=in.nextInt();
		int [][] carpet = new int [n+2][n+2];
		while(m-->0) {
			int x1=in.nextInt(),y1=in.nextInt(),x2=in.nextInt(),y2=in.nextInt();
			for(int i=x1;i<=x2;++i) {
				++carpet[i][y1];
				--carpet[i][y2+1];
			}
		}
		for(int i=1;i<=n;++i) {
			for(int j=1;j<=n;++j) {
				carpet[i][j]+=carpet[i][j-1];
				pw.print(carpet[i][j]+" ");
			}
			pw.println();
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