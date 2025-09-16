package basicMathProblemP1496;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.Arrays;

public class Main {
	public static void main(String [] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int n=in.nextInt();
		long res=0;
		long [] a= new long [n];
		long [] b = new long [n];
		for(int i=0;i<n;++i) {
			a[i]=in.nextLong();
			b[i]=in.nextLong()-1;
		}
		
		Arrays.sort(a);
		Arrays.sort(b);
		
		res+=b[0]-a[0]+1;
		
		for(int i=1;i<n;++i) {
			if(b[i-1]>=a[i]) {
				res+=b[i]-b[i-1];
			}else{
				res+=b[i]-a[i]+1;
			}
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
