package greedyP1080;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.math.BigInteger;
import java.util.Arrays;

public class Main {
	public static void main(String[] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int n=in.nextInt(),a=in.nextInt(),b=in.nextInt();
		PowerAndLimit [] Minister = new PowerAndLimit [n];
		for(int i=0;i<n;++i) {
			Minister[i]=new PowerAndLimit(in.nextInt(), in.nextInt());
		}
		Arrays.sort(Minister);
		
		BigInteger res= BigInteger.valueOf(0);
		BigInteger ans= BigInteger.valueOf(a);
		
		for(PowerAndLimit i:Minister) {
			BigInteger profit=ans.divide(BigInteger.valueOf(i.limit));
			res=res.compareTo(profit)==1?res:profit;
	        ans=ans.multiply(BigInteger.valueOf(i.power));                         
		}
		
		ans=ans.divide(BigInteger.valueOf(Minister[n-1].power));
		ans=ans.divide(BigInteger.valueOf(Minister[n-1].limit));
		res=res.compareTo(ans)==1?res:ans;
		
		pw.println(res);
		in.close();
		pw.flush();
	}
	public static class PowerAndLimit implements Comparable<PowerAndLimit>{
		public int power;
		public int limit;
		public PowerAndLimit() {
		}
		public PowerAndLimit(int p,int l) {
			this.power=p;
			this.limit=l;
		}
		@Override
		public int compareTo(PowerAndLimit other) {
			// TODO 自动生成的方法存根
			if(this.limit*this.power==other.limit*other.power) {
				return this.power-other.power;
			}else {
				return this.limit*this.power-other.limit*other.power;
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