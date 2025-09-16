package prefixAnddiffP1314;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;

public class Main {
	public static int n,m,s;
	public static int [] weight,value;
	public static int [][] ActionInterval;
	public static void main(String [] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		n=in.nextInt();m=in.nextInt();s=in.nextInt();
		weight = new int [n+1];
		value= new int [n+1];
		ActionInterval = new int [m][2]; 
		for(int i=1;i<=n;++i) {
			weight[i] = in.nextInt();
			value[i] = in.nextInt();
		}
		for(int i=0;i<m;++i) {
			ActionInterval[i][0]=in.nextInt();
			ActionInterval[i][1]=in.nextInt();
		}
		int l=0,r=(int)1e6,mid=0;
		long res = Long.MAX_VALUE;
		while(l<=r) {
			mid = (l+r>>1);
//			System.out.println("l="+l+" r="+r+" mid="+mid);
			long curRes = curStandardValue(mid);
			res=Math.min(res,Math.abs(curRes-s));
			if(curRes<=s) {
				r=mid-1;
			}else{
				l=mid+1;
			}
		}
		pw.println(res);
		in.close();
		pw.flush();
	}
	
	public static long curStandardValue(int k) {
//		System.out.println("curk="+k);
		int [] curCounts = new int [n+1];
		int [] curValue = new int [n+1];
		for(int i=1;i<=n;++i) {
			if(weight[i]>=k) {
				curCounts[i]=curCounts[i-1]+1;
				curValue[i]=curValue[i-1]+value[i];
			}else {
				curCounts[i]=curCounts[i-1];
				curValue[i]=curValue[i-1];
			}
		}
		long res = 0L;
		for(int i=1;i<m;++i) {
			res+=(curCounts[ActionInterval[i][1]]-curCounts[ActionInterval[i][0]-1])*
					(curValue[ActionInterval[i][1]]-curValue[ActionInterval[i][0]-1]);
		}
//		System.out.println(res);
		return res;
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
