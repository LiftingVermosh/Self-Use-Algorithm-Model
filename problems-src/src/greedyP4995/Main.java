package greedyP4995;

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
		int n=in.nextInt(),i=0,j=n-1,count=1;
		long res=0;
		int [] stones = new int [n];
		for(i=0;i<n;++i) {
			stones[i]=in.nextInt();
		}
		i=0;
		Arrays.sort(stones);
		res+=stones[j]*stones[j];
		while(i<=j) {
			int ans=stones[j]-stones[i];
			res+=ans*ans;
			if(count%2==1) {
				--j;
			}else {
				++i;
			}
			++count;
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