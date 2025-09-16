package linearTableP3156;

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
        int n=in.nextInt(),m=in.nextInt();
        int [] students= new int [n];
        int [] inquere = new int [m];
        for(int i=0;i<n;++i) {
        	students[i]=in.nextInt();
        }
        for(int i=0;i<m;++i) {
        	inquere[i]=students[in.nextInt()-1];
        }
        for(int i:inquere) {
        	pw.println(i);
        }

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
	    public double nextDouble() throws IOException {
	        tk.nextToken();
	        return (double) tk.nval;
	    }
	    public void close() throws IOException {
	    	br.close();
	    }
	}
}
