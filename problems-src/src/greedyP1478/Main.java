package greedyP1478;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.ArrayList;
import java.util.Collections;

public class Main {
	public static void main(String[] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int n=in.nextInt(),s=in.nextInt(),t=in.nextInt()+in.nextInt(),res=0;
		ArrayList<Integer> power = new ArrayList<Integer>();
		for(int i=0;i<n;++i) {
			int dis=in.nextInt();
			if(dis>t) {
				int waste=in.nextInt();
			}else {
				power.add(in.nextInt());
			}
		}
		Collections.sort(power);
		for(int i=0;i<power.size();++i) {
			s-=power.get(i);
			if(s<=0) {
				break;
			}
			++res;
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
