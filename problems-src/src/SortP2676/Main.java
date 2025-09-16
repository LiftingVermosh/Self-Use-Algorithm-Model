package SortP2676;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.Arrays;

public class Main {

	public static void main(String[] args) throws IOException{
		// TODO 自动生成的方法存根
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int n=in.nextInt();
		long h=in.nextLong();
		long ans=0L;
		int [] prehigh = new int [n];
		for(int i=0;i<n;++i) {
			prehigh[i]=in.nextInt();
		}
		Arrays.sort(prehigh);
		for(int i=n-1;i>=0;--i) {
			ans+=prehigh[i];
			if(h<=ans) {
				pw.println(n-i);
				break;
			}
		}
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
