package P1125;

import java.util.*;

public class Main {
	static boolean [] isPrime = new boolean [100];
	public static void main(String args[]) {
		Scanner in = new Scanner(System.in);
		int [] abc = new int [26];
		isPrime=Eratosthenes(isPrime);
		int min=Integer.MIN_VALUE;
		String string=in.next();
		in.close();
		char [] c =string.toCharArray();
		for(char x:c) {
			++abc[(int)(x-'a')];
		}
		Arrays.sort(abc);
		for(int r:abc) {
			if(r!=0) {
				min=r;
				break;
			}
		}
		if(isPrime[abc[25]-min]) {
			System.out.println("Lucky Word");
			System.out.println(abc[25]-min);
		}else {
			System.out.println("No Answer");
			System.out.println(0);
		}
	}
	public static boolean[] Eratosthenes(boolean[] isPrime) {
		Arrays.fill(isPrime, true);
		isPrime[0]=false;
		isPrime[1]=false;
		int i=2;
		while(i<isPrime.length) {
			int k=2;
			while(isPrime[i]&& i*k<isPrime.length) {
				isPrime[i*k]=false;
				++k;
			}
			++i;
		}
		return isPrime;
	}
}
