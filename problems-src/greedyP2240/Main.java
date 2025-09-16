package greedyP2240;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.Arrays;
import java.util.HashMap;

public class Main {
	public static void main(String[] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int n =in.nextInt(),wegiht=in.nextInt();
		int [][] goods = new int [n][2];
		double [] rate = new double [n];
		HashMap<Double, Integer> rela = new HashMap<Double, Integer>();
		for(int i=0;i<n;++i) {
			goods[i][0]=in.nextInt();
			goods[i][1]=in.nextInt();
			rate[i]=goods[i][1]*1.0/goods[i][0];
			rela.put(rate[i],i);
		}
		Arrays.sort(rate);
		double res=0;
		int ans=0,i=n-1;
		while(ans<=wegiht && i>=0) {
			ans+=goods[rela.get(rate[i])][0];
			res+=goods[rela.get(rate[i])][1];
			--i;
		}
		if(ans>wegiht && ++i>=0) {
			ans-=goods[rela.get(rate[i])][0];
			res-=goods[rela.get(rate[i])][1];
		}
		res+=(wegiht-ans)*1.0/goods[rela.get(rate[i])][0]*goods[rela.get(rate[i])][1];
		pw.println(String.format("%.2f", res));
		pw.flush();
		in.close();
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