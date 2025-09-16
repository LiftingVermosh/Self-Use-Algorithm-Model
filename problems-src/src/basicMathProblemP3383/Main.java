package basicMathProblemP3383;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;

public class Main {
	public static boolean [] isNotPrime;
	public static int [] maxPrime;
	public static void main(String [] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int p=0;
		int n=in.nextInt(),q=in.nextInt();
		maxPrime = new int [n];
		isNotPrime = new boolean [n];
		EulerSieve(n);
		for(int i=2;i<n;++i) {
			if(isNotPrime[i]) {
				continue;
			}
			maxPrime[p++]=i;
		}
		while(q-->0) {
			pw.println(maxPrime[in.nextInt()-1]);
		}
		in.close();
		pw.flush();
	}
	
	public static void EulerSieve(int n) {
	    int[] primes = new int[n]; // 存储素数
	    int cnt = 0; // 素数计数器

	    for (int i = 2; i < n; ++i) {
	        if (!isNotPrime[i]) {
	            primes[cnt++] = i; // 如果i是素数，加入素数数组
	        }
	        for (int j = 0; j < cnt && i * primes[j] < n; ++j) {
	            isNotPrime[i * primes[j]] = true; // 标记i的素数倍为合数
	            if (i % primes[j] == 0) {
	                break; // 关键步骤：保证每个合数只被其最小质因数筛掉
	            }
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
