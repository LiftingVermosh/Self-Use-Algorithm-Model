package violent.enumeration.P1036;
/*
 * 全排列+素数筛
 * 不过埃氏筛时间炸了
 * 拎出来单看吧
 */
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.ArrayList;
import java.util.HashSet;

public class Main {
//	static boolean[] isPrime = new boolean [(int)1e8]; 
	static int overcount=0;
	static HashSet<Integer> res = new HashSet<Integer>();
	public static void main(String[] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int n=in.nextInt(),k=in.nextInt();
		ArrayList<Integer> list = new ArrayList<Integer>();
		int [] nums = new int [n];
		for(int i=0;i<n;++i) {
			nums[i]=in.nextInt();
		}
//		Eratosthenes();

		backtracking(nums,k,0,list);
		pw.println(res.size()+overcount);
		in.close();
		pw.flush();
	}
	
	public static void backtracking(int[] nums, int k,int cur,ArrayList<Integer> list) {
		// TODO 自动生成的方法存根
		if(list.size()==k) {
			int ans=0;
			for(int i:list) {
				ans+=i;
			}
			if(isPrime(ans)) {
				if(!res.contains(ans)) {
					res.add(ans);
				}else {
					++overcount;
				}
			}
		}
		for(int i=cur;i<nums.length;++i) {
			 list.add(nums[i]);
			 backtracking(nums, k, ++cur, list);
			 list.remove(list.size()-1);
		}
	}
	
	public static boolean isPrime(int num) {
		// TODO 自动生成的方法存根
		for(int i=2;i<Math.sqrt(num);++i) {
			if(num%i==0) {
				return false;
			}
		}
		return true;
	}

//	public static void Eratosthenes() {
//		// TODO 自动生成的方法存根
//		Arrays.fill(isPrime, true);
//		for(int i=2;i<Math.sqrt(1e8);++i) {
//			int k=2;
//			while(i*k<1e8) {
//				isPrime[i*k++]=false;
//			}
//		}
//	}
	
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
