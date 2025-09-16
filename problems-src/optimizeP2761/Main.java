package optimizeP2761;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.ArrayList;

public class Main {
	public static void main(String [] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int n = in.nextInt(), m = in.nextInt();
		int res=0;
		final int mod = 10007;
		ArrayList<ArrayList<Integer>> colorHasNums = new ArrayList<ArrayList<Integer>>();
		for(int i =0;i<m;++i) {
			colorHasNums.add(new ArrayList<Integer>());
		}
		int [] values = new int [n],colorTypes = new int [n];
		for(int i=0;i<n;++i) {
			values[i]=in.nextInt();
		}
		for(int i=0;i<n;++i) {
			colorTypes[i]=in.nextInt()-1;
			colorHasNums.get(colorTypes[i]).add(i);
		}
		for(int i=0;i<m;++i) {
			ArrayList<Integer> curColor = colorHasNums.get(i);
			for(int j=0;j<curColor.size();++j) {
				for(int k=j+1;k<curColor.size();++k) {
					if((curColor.get(j)+curColor.get(k))%2==1) {
						continue;
					}
					res = (res+(curColor.get(j)+curColor.get(k)+2)*(values[curColor.get(j)]+values[curColor.get(k)])%mod)%mod;
				}
			}
		}
		pw.println(res);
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
		public double nextDouble() throws IOException{
			tk.nextToken();
			return (double)tk.nval;
		}
		public void close() throws IOException{
			br.close();
		}
	}
}

