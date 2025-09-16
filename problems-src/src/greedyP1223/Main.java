package greedyP1223;

/*
 * 
 */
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
		int n =in.nextInt();
		long res=0;
		Waiter [] waiter = new Waiter[n];
		for(int i=0;i<n;++i) {
			waiter[i]=new Waiter();
			waiter[i].code=i+1;
			waiter[i].waitingTime=in.nextInt();
		}
		Arrays.sort(waiter);
		for(int i=0;i<n;++i) {
			pw.print((waiter[i].code)+" ");
			res+=(n-i-1)*waiter[i].waitingTime;
		}
		pw.println();
		pw.println(String.format("%.2f", res*1.0/(n)));
		in.close();
		pw.flush();
	}
	public static class Waiter implements Comparable<Waiter>{
		public int code;
		public int waitingTime;
		
		@Override
		public int compareTo(Waiter other) {
			return Integer.compare(this.waitingTime, other.waitingTime);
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
