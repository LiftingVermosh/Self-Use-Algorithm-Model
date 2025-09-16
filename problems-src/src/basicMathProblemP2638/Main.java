package basicMathProblemP2638;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;

public class Main {
	public static int n;
	public static long res=0L;
	public static final int [][] states = {{0,0},{1,0},{0,1},{1,1}}; 
//	public static final char [] addToStr 
	public static void main(String [] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		n=in.nextInt();
		int zeros=in.nextInt(),ones=in.nextInt();
		dfs(1,zeros,ones);
		pw.println(res);
		in.close();
		pw.flush();
	}
	
	public static void dfs(int curMemory, int zerosLeft, int onesLeft) {
	    if (n < curMemory || (zerosLeft == 0 && onesLeft == 0)) {
	        ++res;
	        return;
	    }
        for (int[] s : states) {
            if (zerosLeft - s[0] < 0 || onesLeft - s[1] < 0) {
                continue;
            }
            zerosLeft -= s[0];
            onesLeft -= s[1];
            System.out.println("curM=" + curMemory + ",state=" + s[0] + "+" + s[1]);
            dfs(curMemory + 1, zerosLeft, onesLeft); // 递归调用时传递 i + 1
            zerosLeft += s[0];
            onesLeft += s[1];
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