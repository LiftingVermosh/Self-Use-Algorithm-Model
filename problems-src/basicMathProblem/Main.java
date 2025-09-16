package basicMathProblem;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;

public class Main {
	public static int n,res=0;
	public static boolean [] isParallel = new boolean [10001];
	public static void main(String [] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int n =in.nextInt();
		dfs(n, 0);
		pw.println(res);
		in.close();
		pw.flush();
	}
	
	public static void dfs(int p,int q) {
		if(p==0) {
			if(!isParallel[q]) {
				++res;
				isParallel[q]=true;
			}
		}else {
			for(int i=p;i>=1;--i) {
				dfs(p-i, i*(p-i)+q);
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