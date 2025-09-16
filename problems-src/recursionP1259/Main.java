package recursionP1259;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;

public class Main {
	public static void main(String[] args) throws IOException{
//		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int n =in.nextInt(),n0=n;
		in.close();
		StringBuffer str = new StringBuffer();
		for(int i=0;i<n;++i) {
			str.append('o');
		}
		for(int i=0;i<n;++i) {
			str.append('*');
		}
		str.append("--");
		System.out.println(str.toString());
		while(n-->4) {
			str.delete(0, str.length());
			for(int i=0;i<n;++i) {
				str.append('o');
			}
			str.append("--");
			for(int i=0;i<n;++i) {
				str.append('*');
			}
			for(int i=0;i<n0-n;++i) {
				str.append("o*");
			}
			System.out.println(str.toString());
			
			str.delete(0, str.length());
			for(int i=0;i<n;++i) {
				str.append('o');
			}
			for(int i=0;i<n;++i) {
				str.append('*');
			}
			str.append("--");
			for(int i=0;i<n0-n;++i) {
				str.append("o*");
			}
			System.out.println(str.toString());
		}
		str.delete(0, str.length());
		for(int i=n0-4;i>0;--i) {
			str.append("o*");
		}
		System.out.println("ooo--***o*"+str.toString());
		System.out.println("ooo*o**--*"+str.toString());
		System.out.println("o--*o**oo*"+str.toString());
		System.out.println("o*o*o*--o*"+str.toString());
		System.out.println("--o*o*o*o*"+str.toString());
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
