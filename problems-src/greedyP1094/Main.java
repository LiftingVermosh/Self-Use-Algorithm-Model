package greedyP1094;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.Arrays;

public class Main {
	public static void main(String[] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int w=in.nextInt(),n=in.nextInt(),i=0,j=n-1,res=0;
		int [] Souvenirs = new int [n];
		for(i=0;i<n;++i) {
			Souvenirs[i]=in.nextInt();
		}
		i=0;
		Arrays.sort(Souvenirs);
		while(i<=j) {
			if(Souvenirs[i]+Souvenirs[j]<=w) {
				++i;--j;++res;
			}else {
				--j;++res;
			}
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