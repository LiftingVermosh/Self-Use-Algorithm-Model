package SortP5143;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.Arrays;

public class Main {
	public static void main(String [] args) throws IOException{
		PrintWriter pr = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int n= in.nextInt();
		double res=0;
		int [][] loc = new int [n][3];
		for(int i=0;i<n;++i) {
			loc[i][0]=in.nextInt();
			loc[i][1]=in.nextInt();
			loc[i][2]=in.nextInt();
		}
		Arrays.sort(loc,(int[]o1,int[]o2)->{
			return o1[2]-o2[2];
		});
		for(int i=0;i<n-1;++i) {
			res+=Math.sqrt(((loc[i][0]-loc[i+1][0])*(loc[i][0]-loc[i+1][0]))+((loc[i][1]-loc[i+1][1])*(loc[i][1]-loc[i+1][1]))+((loc[i][2]-loc[i+1][2])*(loc[i][2]-loc[i+1][2])));
		}
		pr.println(String.format("%.3f", res));
		in.close();
		pr.flush();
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
		public double nextDouble() throws IOException{
			tk.nextToken();	
			return (double)tk.nval;
		}
		public void close() throws IOException{
			br.close();
		}
	}
}
