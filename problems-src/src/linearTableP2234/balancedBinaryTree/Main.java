package linearTableP2234.balancedBinaryTree;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.TreeSet;

public class Main {
	public static void main(String [] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int n = in.nextInt(),res=0;
		TreeSet<Integer> dayProfit = new TreeSet<Integer>();
		res+=in.nextInt();
		dayProfit.add(res);
		for(int i=1;i<n;++i) {
			int p=in.nextInt();
			int l=(dayProfit.ceiling(p)==null)?-1:dayProfit.ceiling(p);
			int s=(dayProfit.floor(p)==null)?-1:dayProfit.floor(p);
			if(l==-1) {
				res+=p-dayProfit.last();
			}else if(s==-1){
				res+=dayProfit.first()-p;
			}else {
				res+=Math.min(l-p,p-s);
			}
			dayProfit.add(p);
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
