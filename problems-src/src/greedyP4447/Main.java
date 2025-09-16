package greedyP4447;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int n=in.nextInt(),count=1,res=Integer.MAX_VALUE,max=Integer.MIN_VALUE;
		TreeMap<Integer, Integer> Contestants = new TreeMap<Integer, Integer>();
		for(int i=0;i<n;++i) {
			int key=in.nextInt();
			Contestants.compute(key,(k,v)->{
				return v==null?1:++v;
			});
			max=Math.max(max,Contestants.get(key));
		}
		List<Integer> keyList = new ArrayList<>(Contestants.keySet());
		int l=keyList.size();
		if(max>1) {
			if(l==1) {
				res=1;
			}
			for(int i=0;i<l-1;++i) {
				if(Contestants.get(keyList.get(i))!=0) {
					if(keyList.get(i)+1==keyList.get(i+1)) {
						++count;
						Contestants.compute(keyList.get(i),(k,v)->{
							return v==0?0:--v;
						});
					}else {
						res=Math.min(count, res);
						count=1;
					}	
				}
			}
		}else if(max==1){
			for(int i=0;i<l-1;++i) {
				if(keyList.get(i)+1!=keyList.get(i+1)) {
					res=Math.min(res, count);
					count=1;
				}else {
					++count;
				}
			}
			res=Math.min(count, res);
		}
		pw.println(res);
		in.close();
		pw.flush();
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
	    public double nextDouble() throws IOException {
	        tk.nextToken();
	        return (double) tk.nval;
	    }
	    public void close() throws IOException {
	    	br.close();
	    }
	}
}