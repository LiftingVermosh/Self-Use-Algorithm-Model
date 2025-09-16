package FunctionP5736;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
	static int l = (int)1e5+1;
	static boolean [] isPrime = new boolean[l];
	public static void main(String[] args) {
		// TODO 自动生成的方法存根
		Scanner in = new Scanner(System.in);
		int n= in.nextInt();
		ArrayList<Integer> resArrayList = new ArrayList<Integer>();
		Eratosthenes(isPrime);
		while(n-->0) {
			int curnum=in.nextInt();
			if(isPrime[curnum]) {
				resArrayList.add(curnum);
			}
		}for(int r:resArrayList) {
			System.out.print(r+" ");
		}
	}
	public static boolean [] Eratosthenes(boolean [] isPrime) {
		Arrays.fill(isPrime, true);
		isPrime[0]=false;
		isPrime[1]=false;
		int i=2;
		while(i<l) {
			int k=2;
			while(i*k<l && isPrime[i]) {
				isPrime[i*k]=false;
				k++;
			}
			i++;
		}
		return isPrime;
	}
}
