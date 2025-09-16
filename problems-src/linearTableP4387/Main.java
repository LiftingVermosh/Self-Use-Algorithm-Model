package linearTableP4387;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;
import java.util.Stack;

public class Main {
	public static void main(String [] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		Stack<Integer> pushed = new Stack<Integer>();
		int q = in.nextInt(),q0=q;
		boolean [] res = new boolean [q];
		Arrays.fill(res, true);
		while(q>0) {
			int n = in.nextInt(),i=0;
			int [] poped = new int [n];
			while(i++<n) {
				int x=in.nextInt();
				pushed.push(x);
			}
			i=0;
			while(i<n) {
				poped[i++]=in.nextInt();
			}
			i=0;
			while(!pushed.isEmpty()) {
				if(pushed.pop()!=poped[i++]) {
					res[q0-q]=false;
					pushed.clear();
					break;
				}
			}
			--q;
		}
		for(boolean i:res) {
			if(i) {
				pw.println("Yes");
			}else {
				pw.println("No");
			}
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
