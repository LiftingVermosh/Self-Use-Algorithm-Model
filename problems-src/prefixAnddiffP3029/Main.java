package prefixAnddiffP3029;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class Main {
	public static void main(String [] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int n = in.nextInt(), res= Integer.MAX_VALUE;
		HashMap<Integer, Integer> cate = new HashMap<Integer, Integer>();
		HashSet<Integer> curCate = new HashSet<Integer>();
		int [][] cows = new int [n][2];
		for(int i=0;i<n;++i) {
			cows[i][0]=in.nextInt();
			cows[i][1]=in.nextInt();
			if(!cate.containsKey(cows[i][1])){
				cate.put(cows[i][1], 0);
			}
		}
		Set<Integer> c = cate.keySet();
		Arrays.sort(cows,(int [] o1, int [] o2)->{
			return o1[0]-o2[0];
		});
		int s = 0,f = 0;
		for(;f<n;++f) {
			cate.put(cows[f][1], cate.get(cows[f][1])+1);
			curCate.add(cows[f][1]);
			if(cate.get(cows[s][1])>1) {
				cate.put(cows[s][1], cate.get(cows[s][1])-1);
				++s;
			}
			if(curCate.size() == c.size()) {
				res =Math.min(cows[f][0]-cows[s][0], res);
			}	
		}
		while(cate.get(cows[s][1])>1) {
			++s;
			res =Math.min(cows[f][0]-cows[s][0], res);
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
