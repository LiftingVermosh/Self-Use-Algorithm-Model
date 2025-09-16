package recursionP3612;

import java.util.Scanner;

public class Main {
	public static void main(String [] argd) {
		Scanner in = new Scanner(System.in);
		String s = in.next();
		long n = in.nextLong();
		in.close();
		int l0 = s.length();
		long l=0;
		if(l0%2==1) {
			l=l0*2;
		}
		int loc=(int)findloc(l,n);
		if(l0%2==1) {
			l0*=2;
			StringBuffer str = new StringBuffer(s);
			StringBuffer str1 = new StringBuffer(s);
			str.append(str1.reverse());
			s=str.toString();
		}
		System.out.println(s);
		System.out.println(l0>loc?loc:2*l0-loc);
		System.out.println(l0>loc?s.charAt(loc):s.charAt(2*l0-loc));
	}

	private static long findloc(long l, long n) {
		// TODO 自动生成的方法存根
		if(n<=l) {
			return n;
		}
		long count=1;
		while(l*count<n) {
			count*=2;
		}
		count/=2;
		return findloc(l, l*count-(n-l*count));
	}
}
//StringBuffer str = new StringBuffer();
//StringBuffer cur = new StringBuffer();
//StringBuffer invcur = new StringBuffer();
//cur.append(s);
//invcur.append(s);
//while(str.length()<n) {
//	cur.append(str);
//	invcur.append(str);
//	invcur.reverse();
//	str.append(cur);
//	str.append(invcur);
//	cur.delete(0, cur.length());
//	invcur.delete(0, invcur.length());
//}
//System.out.println(str.toString());
//System.out.println(str.toString().charAt(n));