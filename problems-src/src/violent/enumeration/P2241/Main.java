package violent.enumeration.P2241;

import java.util.Scanner;

public class Main {
	static int n,m;
	public static void main(String[] args) {
		// TODO 自动生成的方法存根
		Scanner in = new Scanner(System.in);
		n=in.nextInt();
		m=in.nextInt();
		in.close();
		long ans=0L,sqr=0L;
		swap(n,m);
		for(int i=1;i<=n;++i) {
			for(int j=1;j<=m;++j) {
				ans+=(m+1-j)*(n+1-i);
			}
			sqr+=(m+1-i)*(n+1-i);
		}
		System.out.println((sqr)+" "+(ans-sqr));
	}

	private static void swap(int n, int m) {
		// TODO 自动生成的方法存根
		if(n>m);{
			int t=m;
			m=n;
			n=t;
		}
	}
}
