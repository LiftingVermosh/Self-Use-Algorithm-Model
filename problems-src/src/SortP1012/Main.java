package SortP1012;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO 自动生成的方法存根
		Scanner in = new Scanner(System.in);
		int n = in.nextInt();
		String[] nums = new String [n];
		while(n-->0) {
			nums[n]=in.next();
		}
		Arrays.sort(nums,(String o1,String o2)->{
			return (o2+o1).compareTo(o1+o2);
		});
		StringBuffer str = new StringBuffer();
		for(String s:nums) {
			str.append(s);
		}
		String s = str.toString();
		if(s.length()>0 && s.charAt(0)=='0') {
			System.out.println(0);
		}else {
			System.out.println(s);
		}
		in.close();
	}

}
