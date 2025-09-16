package FunctionP5740;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO 自动生成的方法存根
		Scanner inScanner = new Scanner(System.in);
		int n = inScanner.nextInt(),i=0,Max=Integer.MIN_VALUE,loc=-1;;
		inScanner.nextLine();
		String[] nameStrings = new String [n];
		int [] scores= new int [3],res = new int [3];
		while(i<n) {
			nameStrings[i]=inScanner.next();
			scores[0]=inScanner.nextInt();
			scores[1]=inScanner.nextInt();
			scores[2]=inScanner.nextInt();
			if(Max<scores[0]+scores[1]+scores[2]) {
				Max=scores[0]+scores[1]+scores[2];
				res=Arrays.copyOf(scores, 3);
				loc=i;
			}
			++i;
		}
		System.out.print(nameStrings[loc]+" ");
		for(int x:res) {
			System.out.print(x+" ");
		}
	}
}
