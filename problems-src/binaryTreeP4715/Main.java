package binaryTreeP4715;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;

public class Main {
	public static void main(String [] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int p=in.nextInt();
		int n=(int)Math.pow(2, p);
		coun [] rate = new coun [n];
		for(int i=0;i<n;++i) {
			rate[i]=new coun();
			rate[i].ab=in.nextInt();
			rate[i].num=i+1;
		}
		while(p>1) {
			for(int i=0;i<Math.pow(2, p);i+=2) {
				rate[i/2]=rate[i].ab>rate[i+1].ab?rate[i]:rate[i+1];
			}
			--p;
		}
		pw.println(rate[0].ab>rate[1].ab?rate[1].num:rate[0].num);
		in.close();
		pw.flush();
	}
	public static class coun{
		public int ab,num;
		public coun() {
			
		}
		public coun(int a,int n) {
			this.ab=a;
			this.num=n;
		}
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
