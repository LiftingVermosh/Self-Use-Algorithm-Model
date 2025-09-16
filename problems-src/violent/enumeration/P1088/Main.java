package violent.enumeration.P1088;
/*全排列TLE
 * 
 */
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.ArrayList;

public class Main {
	static ArrayList<String> res =new ArrayList<String>();
	static ArrayList<Integer> cur =new ArrayList<Integer>();
	public static void main(String[] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int n=in.nextInt(),m=in.nextInt();
		StringBuffer str = new StringBuffer();
		for(int i=0;i<n;++i) {
			str.append(in.nextInt());
			str.append(' ');
		}
		backtracking(n);
		System.out.println(res.get(m+res.indexOf(str.toString())));
		in.close();
		pw.flush();
	}
	
	public static void backtracking(int n) {
		// TODO 自动生成的方法存根
		if(cur.size()==n) {
			StringBuffer str = new StringBuffer();
			for(int i:cur) {
				str.append(i);
				str.append(' ');
			}
			res.add(str.toString());
			return;
		}
		for(int i=1;i<=n;++i) {
			if(!cur.contains(i)) {
				cur.add(i);
				backtracking(n);
				cur.remove(cur.size()-1);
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
