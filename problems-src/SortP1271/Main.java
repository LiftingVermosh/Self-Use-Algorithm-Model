package SortP1271;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.Arrays;

public class Main {

	public static void main(String[] args) throws IOException {
		// TODO 自动生成的方法存根
		Read in = new Read();
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		int n=in.nextInt();
		int m=in.nextInt();
		int i=0;
		int [] cand = new int [n];
		while(i<m) {
			++cand[in.nextInt()-1];
			++i;
		}
		for(i=0;i<n;i++) {
			while(cand[i]-->0) {
				pw.print((i+1)+" ");
			}
		}
		pw.flush();
	}
    public static class Read{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer tk = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
        public int nextInt()throws IOException {
            tk.nextToken();
            return (int)tk.nval;
        }
        public long nextLong()throws IOException {
            tk.nextToken();
            return (long)tk.nval;
        }
        public double nextDouble()throws IOException {
            tk.nextToken();
            return (double)tk.nval;
        }
        public void close()throws IOException {
            br.close();
        }
    }
}
