package searchP2404;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.ArrayList;

public class Main {
	public static ArrayList<ArrayList<Integer>> res = new ArrayList<ArrayList<Integer>>();
	public static ArrayList<Integer> cur = new ArrayList<Integer>();
	public static int n;
	public static void main(String[] args) throws IOException {
	    PrintWriter pw = new PrintWriter
	    		(new OutputStreamWriter(System.out));
	    Read in = new Read();
	    n = in.nextInt();
	    dfs(n, 1);
	    for(int i=0;i<res.size();++i) {
	    	cur = res.get(i);
	    	for(int j=0;j<cur.size();++j) {
	    		pw.print(cur.get(j));
	    		if(j!=cur.size()-1) {
	    			pw.print('+');
	    		}
	    	}
	    	pw.println();
	    }
		in.close();
	    pw.flush();
    }
	
	public static void dfs(int numsLeft,int curIndex) {
		if(numsLeft==0) {
			res.add(new ArrayList<Integer>(cur));
			return;
		}
		for(int i=curIndex;i<=numsLeft;++i) {
			cur.add(i);
			dfs(numsLeft-i, i);
			cur.remove(cur.size()-1);
		}
	}
	public static class Read {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer tk = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));

        public int nextInt() throws IOException {
            tk.nextToken();
            return (int) tk.nval;
        }

        public long nextLong() throws IOException {
            tk.nextToken();
            return (long) tk.nval;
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
