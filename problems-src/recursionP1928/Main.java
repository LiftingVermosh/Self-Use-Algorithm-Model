package recursionP1928;

import java.util.Scanner;
import java.util.Stack;

public class Main {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
//		Stack<Character> mp = new Stack<Character>();
		String s = in.nextLine();
		char [] c = s.toCharArray();
		int [] repeatnum= new int [11];
		String [] repeatStrings = new String [11];
		StringBuffer str = new StringBuffer();
		StringBuffer cur = new StringBuffer();
		StringBuffer num = new StringBuffer();
		StringBuffer let = new StringBuffer();
		int count=1;
		for(char x:c) {
			if(x=='[') {
				str.append(let);
				let.delete(0, let.length());
				++count;
			}else if(x==']') {
				repeatStrings[count]=let.toString();
				while(repeatnum[count]-->0) {
					cur.append(repeatStrings[count]);
				}
				str.append(cur);
				cur.delete(0, cur.length());
				--count;
			}else if(x>'0' && x<'9'){
				num.append(x);
			}else {
				if(num.length()!=0 && repeatnum[count]==0) {
					repeatnum[count]=Integer.parseInt(num.toString());
				}
				let.append(x);
			}
		}
		System.out.println(str.toString());
		in.close();
	}
}
