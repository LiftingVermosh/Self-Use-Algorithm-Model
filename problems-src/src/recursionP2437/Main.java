package recursionP2437;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;

public class Main {
	public static void main(String[] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int m = in.nextInt();
		int n = in.nextInt();
		String [] dp = new String [n+1];
		dp[0]="0";
		dp[1]="1";
		if(n>1) {
			dp[2]="2";
		}
		for(int i=3;i<=n;++i) {
			dp[i]=HighAccuracyAddition(dp[i-2], dp[i-1]);
		}
		pw.println(dp[n-m]);
		in.close();
		pw.flush();
	}
	public static String HighAccuracyAddition(String s1,String s2) {
		StringBuffer str = new StringBuffer();
		int l1=s1.length(),l2=s2.length(),count=0;;
		for(int i=0;i<Math.min(l2, l1);++i) {
			int n1 = (int)(s1.charAt(l1-1-i)-'0');
			int n2 = (int)(s2.charAt(l2-1-i)-'0');
			int ans=n1+n2+count;
			str.append(ans%10);
			count=ans>=10?(ans)/10:0;
		}
		String s = s1.length() > s2.length() ? s1 : s2;
		for (int i = Math.max(l1, l2) - Math.min(l1, l2) - 1; i >= 0; --i) {
		    int num = (int) (s.charAt(i) - '0') + count;
		    str.append(num % 10);
		    count = num / 10;
		}
		if (count > 0) {
		    str.append(count);
		}
		return str.reverse().toString();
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
