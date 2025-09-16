package greedyP1208;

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
		int n =in.nextInt(),m=in.nextInt(),res=0,i=0,n0=n;
		MilkProvider [] milkProviders = new MilkProvider[m];
		for(i=0;i<m;++i) {
			milkProviders[i]= new MilkProvider(in.nextInt(),in.nextInt());
		}
		Arrays.sort(milkProviders);
		i=0;
		while(n>0) {
			n-=milkProviders[i].yield;
			res+=milkProviders[i].price*milkProviders[i].yield;
			++i;
		}
		if(n<0) {
			--i;
			res-=milkProviders[i].price*milkProviders[i].yield;
			n+=milkProviders[i].yield;
			res+=n*milkProviders[i].price;
		}
		pw.println(res);
		in.close();
		pw.flush();
	}
	public static class MilkProvider implements Comparable<MilkProvider>{
		public int price;
		public int yield;
		public MilkProvider() {
		}
		public MilkProvider(int p,int y) {
			this.price=p;
			this.yield=y;
		}
		@Override
		public int compareTo(MilkProvider other) {
			// TODO 自动生成的方法存根
			if(this.price==other.price) {
				return Integer.compare(this.yield, other.yield);
			}else {
				return Integer.compare(this.price, other.price);

			}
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
	    public double nextDouble() throws IOException {
	        tk.nextToken();
	        return (double) tk.nval;
	    }
	    public void close() throws IOException {
	    	br.close();
	    }
	}
}
