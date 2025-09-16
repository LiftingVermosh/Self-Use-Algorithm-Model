package recursionP1010;
/*
 * 每一位单独拎出来位运算应该是可行的，不过我菜
 * [蒟蒻打表.jpg]
 */
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;


public class Main {
	static String [] NumstoBinary =new String [(int)2e4+1];
	public static void main(String[] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int n =in.nextInt();
		NumstoBinary[1]="2(0)";
		NumstoBinary[2]="2";
		for(int i=3;i<=n;++i) {
			NumstoBinary[i]=numstobinary(i);
		}
		pw.println(NumstoBinary[n]);
		in.close();
		pw.flush();
	}
	public static String numstobinary(int n) {
		StringBuffer str = new StringBuffer();
		int n0=2;
		//记忆化
		if(NumstoBinary[n]!=null) {
			return NumstoBinary[n];
		}
		//奇数直接前面的偶数+1(2(0))即可
		if(n%2==1) {
			str.append(NumstoBinary[n-1]);
			str.append('+');
			str.append(NumstoBinary[1]);
			return str.toString();
		}else {
			int p=1;
			//找最贴近的幂的次数
			while(n0<=n) {
				++p;
				n0*=2;
			}
			--p;
			int seg=1<<p;
			//2的次方要特判
			if(n==seg) {
				str.append("2(");
				str.append(NumstoBinary[p]);
				str.append(")");
				return str.toString();				
			}else {
				str.append(NumstoBinary[seg]);
				str.append('+');
				str.append(numstobinary(n-seg));
				return str.toString();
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
