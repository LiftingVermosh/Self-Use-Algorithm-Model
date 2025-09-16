package violent.enumeration.P1157;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class Main {
	static LinkedList<ArrayList<Integer>> res = new LinkedList<ArrayList<Integer>>();
	static ArrayList<Integer> cur = new ArrayList<Integer>();
	public static void main(String[] args) throws IOException{
		// TODO 自动生成的方法存根
		Read in = new Read();
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		int n=in.nextInt(),r=in.nextInt();
		backtracking(n,r,1);
		for(ArrayList<Integer> a:res) {
			for(int i:a) {
				pw.print(String.format("%3d", i));
			}
			pw.println();
		}
		pw.flush();
	}
	private static void backtracking(int n, int r,int s) {
		// TODO 自动生成的方法存根
		if(cur.size()==r) {
			res.add(new ArrayList<Integer>(cur));
			return;
		}
		for(int i=s;i<=n;++i) {
//			if(!cur.contains(i)) {
				cur.add(i);
//			}else {
//				continue;
//			}
			backtracking(n, r, i+1);
			cur.remove(cur.size()-1);
		}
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
		public double nextDouble() throws IOException{
			tk.nextToken();	
			return (double)tk.nval;
		}
		public void close() throws IOException{
			br.close();
		}
	}
}
