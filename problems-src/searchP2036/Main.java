package searchP2036;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;

public class Main {
	public static int n=0;
	public static Long res=Long.MAX_VALUE;
	public static int [][]  sourAndBitter;
    public static void main(String[] args) throws IOException {
    PrintWriter pw = new PrintWriter
    		(new OutputStreamWriter(System.out));
    Read in = new Read();
    n=in.nextInt();
    sourAndBitter = new int [n][2];
    for(int i=0;i<n;++i) {
    	sourAndBitter[i][0]=in.nextInt();
    	sourAndBitter[i][1]=in.nextInt();
    }
    for(int i=1;i<=n;++i) {
    	dfs(1, 0, 0, i, 0);
    }
    pw.println(res);
	in.close();
    pw.flush();
}
    
    public static void dfs(long curSour,long curBitter,int curSize,int targetSize,int curStart) {
    	if(curSize==targetSize) {
    		res=Math.min(res,Math.abs(curSour-curBitter));
    		return;
    	}
    	for(int i=curStart;i<n;++i) {
    		long nextSour=curSour*sourAndBitter[i][0];
    		long nextBitter=curBitter+sourAndBitter[i][1];
    		dfs(nextSour,nextBitter,curSize+1,targetSize,i+1);;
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
