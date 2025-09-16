package P5738;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO 自动生成的方法存根
		Scanner in = new Scanner(System.in);
		int n = in.nextInt();
		int m = in.nextInt();
		int [] scores = new int[m];
		double res =Integer.MIN_VALUE;
		while(n-->0) {
			int i=0;
			while(i<m) {
				scores[i++]=in.nextInt();
			}
			res=Math.max(res,averageScores(scores));
		}
		System.out.println(String.format("%.2f", res));
	}
	public static double averageScores(int [] scores) {
		int aver=0,l=scores.length-2;
		Arrays.sort(scores);
		for(int i=1;i<l+1;i++) {
			aver+=scores[i];
		}
		return aver*1.0/l;
	}
}
