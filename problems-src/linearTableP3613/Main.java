package linearTableP3613;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.HashMap;

public class Main {
	public static void main(String[] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int n=in.nextInt(),q=in.nextInt();
		HashMap<Integer, Integer> cabinet = new HashMap<Integer, Integer>();
		while(q-->0) {
			int type =in.nextInt();
			if(type==1) {
				int i =in.nextInt(),j=in.nextInt();
				cabinet.put(i*((int)1e5)+j, in.nextInt());
			}else if(type==2) {
				pw.println(cabinet.get(in.nextInt()*((int)1e5)+in.nextInt()));
			}
		}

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
