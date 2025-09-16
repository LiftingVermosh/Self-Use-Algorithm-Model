package FunctionP5743;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO 自动生成的方法存根
		Scanner in = new Scanner(System.in);
		int n=in.nextInt();
		int [] dp = new int [n];
		dp[0]=1;
		for(int i=1;i<n;i++) {
			dp[i]=2*(1+dp[i-1]);
		}
		System.out.println(dp[n-1]);
	}
}
