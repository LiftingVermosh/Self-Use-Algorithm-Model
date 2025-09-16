package P5739;

import java.util.Scanner;


public class Main {

	public static void main(String[] args) {
		// TODO 自动生成的方法存根
		Scanner in = new Scanner(System.in);
		int n=in.nextInt();
//		int [] dp = new int [n+1];
//		dp[0]=1;
//		for(int i=1;i<=n;i++) {
//			dp[i]=dp[i-1]*i;
//		}
//		System.out.println(dp[n]);
		System.out.println(func(n));
	}
	public static int func(int n) {
		if(n==1 || n==0) {
			return 1;
		}
		return n*func(--n);
	}
}
