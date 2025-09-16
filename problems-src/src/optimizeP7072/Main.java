package optimizeP7072;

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
		int n =in.nextInt(), k=0, m =in.nextInt();
		int [] scoresNum = new int [601];
		int [] res =new int [n];
		for(int i=0;i<n;++i){
			int j =600,ans=0,scores = in.nextInt(),loc =Math.max(1, (i+1)*m/100);
			++scoresNum[scores];
			for(;j>=0 && ans<loc;--j) {
				ans+=scoresNum[j];
			}
			res[k++]=++j;
		}
		for(int i:res) {
			pw.print(i+" ");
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

