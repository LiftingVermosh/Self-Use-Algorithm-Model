package FunctionP1217;

import java.util.Arrays;
import java.util.Scanner;
import java.util.TreeSet;

public class Main {
	
	public static void main(String[] args) {
		// TODO 自动生成的方法存根
		TreeSet<Integer> res = new TreeSet<Integer>();
		Scanner in =new Scanner(System.in);
		int a = in.nextInt();
		int b = in.nextInt();
		boolean [] isPrime = new boolean [Math.min(9989900, b)];
		isPrime=Eratosthenes(isPrime);
		in.close();
		System.out.println(isPrime[9743479]);
		for(int i=a;i<Math.min(9989900, b);++i) {
			if(isPrime[i] && isPalindromes(i)){
				res.add(i);
			}
		}
		for(int i:res) {
			System.out.println(i);
		}
		
	}
	public static boolean [] Eratosthenes(boolean [] isPrime) {
		int l=isPrime.length;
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
	public static boolean isPalindromes(int i) {
		StringBuffer str= new StringBuffer();
		str.append(i);
		if(str.length()>2 && str.length()%2==0) {
			return false;
		}
		if(str.toString().equals(str.reverse().toString())) {
			return true;
		}
		return false;
	}
}
