package searchAdvanceCF525E;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.Arrays;

public class Main {
	public static final int MNBF = 21; // Max Number that can Be Factorilated in range of 1e16
	public static int n, k, res = 0;
	public static long S;
	public static long [] aftFactorilated = new long [MNBF];
	public static int [] nums;
	public static void main(String [] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		n = in.nextInt();
		k = in.nextInt();
		S = in.nextLong();
		nums = new int [n];
		// 预处理阶乘数组
		aftFactorilated[0] = aftFactorilated[1] = 1;
		for(int i = 2; i < MNBF; ++i) {
			aftFactorilated[i] = i * aftFactorilated[i - 1]; 
		}
		// 数据读入
		for (int i = 0; i < n; ++i) {
			nums[i] = in.nextInt();
		}
		// 排序
		Arrays.sort(nums);
		// 搜索结果
		dfs(0, S, k);
		// 输出结果
		pw.println(res);
		in.close();
		pw.flush();
	}
	
	public static void dfs(int index, long target, int replacedTimesLeft) {
//		System.out.println(index);
		if(target == 0) {
			++res;
			return;
		}else if(target < 0){
			return;
		}
		for(int i = index; i < n; ++i) {
			dfs(i + 1, target - nums[i], replacedTimesLeft);
			if(nums[i] < MNBF) {
				dfs(i + 1, target - aftFactorilated[nums[i]], replacedTimesLeft - 1);
			}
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
