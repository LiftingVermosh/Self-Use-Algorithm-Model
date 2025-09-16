package FunctionP5737;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
	static int l = (int)3e3+1;
	static boolean [] isLeapYear = new boolean[l];
	public static void main(String[] args) {
		// TODO 自动生成的方法存根
		Scanner in = new Scanner(System.in);
		int startyear= in.nextInt();
		int endyear=in.nextInt();
		ArrayList<Integer> resArrayList = new ArrayList<Integer>();
		JudgeLeapYear(isLeapYear);
		for(int i=startyear;i<=endyear;i++) {
			if(isLeapYear[i]) {
				resArrayList.add(i);
			}
		}
		System.out.println(resArrayList.size());
		for(int r:resArrayList) {
			System.out.print(r+" ");
		}
	}
	public static boolean [] JudgeLeapYear(boolean [] isPrime) {
		Arrays.fill(isPrime, false);
		for(int i=0;i<l;i++) {
			if(i%100!=0 && i%4==0) {
				isPrime[i]=!isPrime[i];
			}else if(i%400==0){
				isPrime[i]=!isPrime[i];
			}
		}
		return isPrime;
	}
}
