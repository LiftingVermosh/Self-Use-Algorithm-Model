package SortP1068;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.Arrays;

public class Main {

	public static void main(String[] args) throws IOException{
		// TODO 自动生成的方法存根
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int n = in.nextInt(),m=in.nextInt();
		m=(int)Math.floor(m*1.5);
		int l=n-m,j=0,l0=l;
		int [][] nums = new int [n][2];
		for(int i=0;i<n;++i) {
			nums[i][0]=in.nextInt();
			nums[i][1]=in.nextInt();
		}
		Arrays.sort(nums,(int[] o1,int[] o2)->{
			return o1[1]-o2[1];
		});
		for(j=n-1;j>=l;--j) {
			if(j<n-1 && j!=l && nums[j][1]==nums[j+1][1]) {
				--l;
			}
		}
		pw.println(nums[j+1][1]+" "+(n-1-j));
		for(int i=n-1;i>j;--i) {
			pw.println(nums[i][0]+" "+nums[i][1]);
		}
		pw.flush();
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