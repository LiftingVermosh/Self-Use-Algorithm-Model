package setP4305;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;

public class Main {
	public static void main(String [] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int t= in.nextInt();
//		boolean [] hasEmerged = new boolean[(int)5e4+1];
		while(t-->0){
			int n=in.nextInt();
			LinkedList<Integer> curRes = new LinkedList<Integer>();
			HashSet<Integer> hasEmerged = new HashSet<Integer>();
			while(n-->0) {
				int a =in.nextInt();
				if(hasEmerged.contains(a)) {
					continue;
				}else {
					hasEmerged.add(a);
					curRes.add(a);
				}
			}
			for(int i:curRes) {
				pw.print(i+" ");
			}
			pw.println();
			curRes.clear();
		}
		in.close();
		pw.flush();
	}
	
//	public static int hashNum(int x) {
//		return (x^(x>>16))%49999;
//	}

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
