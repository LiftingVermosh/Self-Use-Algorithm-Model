package optimizeP1638;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.HashSet;
public class Main {
	public static void main(String [] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int n = in.nextInt(), category = in.nextInt(), res = Integer.MAX_VALUE;
		int [] picts = new int [n];
		int [] nums = new int [category+1];
		HashSet<Integer> curIncludeCate = new HashSet<Integer>();
		int p = 0, l = 0, r = 0;
		for(int i = 0; i < n; ++i) {
			picts[i] = in.nextInt();
			if(!curIncludeCate.contains(picts[i])) {
				curIncludeCate.add(picts[i]);
			}
			++nums[picts[i]];
			if(curIncludeCate.size() == category) {
				while(nums[picts[p]] > 1) {
					--nums[picts[p]];
					++p;
					}
				if(res > i - p + 1) {
					res = i - p + 1;
					l=p+1;
					r=i+1;
				}
			}
		}
		pw.println(l+" "+r);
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
