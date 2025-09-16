package recusionP1464;
/* 
 * 如果你有幸翻到这一篇代码——
 * 致Java 8 Subtask#0全AC Subtask#1全WA (UnAccepted 100 是真生草)
 * a,b,c输入范围>Integer.MAX_VALUE
 * w函数传参时得传long型
 * 但是记忆化搜索的数组下标只能是int型
 * 可以在>20的特判后强转一下（因为以后调用时参数必定小于20）
 */
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.ArrayList;
import java.util.Arrays;

public class Main {
	public static long [][][] res = new long [21][21][21]; 
	public static boolean [][][] vis = new boolean [21][21][21]; 
	public static void main(String [] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		for(boolean a[][]:vis) {
			for(boolean b[]:a) {
				Arrays.fill(b,false);
			}
		}
		ArrayList<ArrayList<Long>> list = new ArrayList<ArrayList<Long>>();
		boolean encountNativeOne=false;
		while(!encountNativeOne) {
			long a=in.nextLong(),b=in.nextLong(),c=in.nextLong();
			if(a==-1 && b==-1 && c==-1) {
				encountNativeOne=true;
				break;
			}
			ArrayList<Long> cur = new ArrayList<Long>();
			cur.add(a);
			cur.add(b);
			cur.add(c);
			list.add(cur);
		}
		for(ArrayList<Long> cur:list) {
			long a=cur.get(0);
			long b=cur.get(1);
			long c=cur.get(2);
			pw.println("w("+a+", "+b+", "+c+") = "+w(a, b, c));
		}
		in.close();
		pw.flush();
	}
	public static long w(long a0,long b0,long c0) {
		if(a0<=0 || b0<=0 || c0<=0) {
			return 1;
		}
		if(a0>20 || b0>20 || c0>20) {
			return w(20, 20, 20);
		}
		int a=(int)a0;
		int b=(int)b0;
		int c=(int)c0;
		if(vis[a][b][c]) {
			return res[a][b][c];
		}else {
			if(a<b && b<c) {
				vis[a][b][c]=true;
				return res[a][b][c]=w(a, b, c-1)+w(a, b-1, c-1)-w(a, b-1, c);
			}else {
				vis[a][b][c]=true;
				return res[a][b][c]=w(a-1, b, c)+w(a-1, b-1, c)+w(a-1, b, c-1)-w(a-1, b-1, c-1);
			}
		}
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
