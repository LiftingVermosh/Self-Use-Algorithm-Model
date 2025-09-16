package FunctionP1304;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.IntFunction;

public class Main {
	static int l = (int)1e4+1;
	static boolean [] isPrime = new boolean[l];
	public static void main(String[] args) {
		// TODO 自动生成的方法存根
		Scanner in = new Scanner(System.in);
		int n= in.nextInt();
		HashMap<Integer, String> Goldbach = new HashMap<Integer, String>();
		ArrayList<Integer> prime = new ArrayList<Integer>();
		Eratosthenes(isPrime);
		for(int i=2;i<=n;i++) {
			if(isPrime[i]) {
				prime.add(i);
			}
		}
		for(int i=0;i<prime.size();i++) {
			for(int j=i;j<prime.size();j++) {
				if((prime.get(i)+prime.get(j))%2==0 && !Goldbach.containsKey(prime.get(i)+prime.get(j))) {
					Goldbach.put(prime.get(i)+prime.get(j),new StringBuffer("="+prime.get(i)+"+"+prime.get(j)).toString());
				}
			}
		}
		Integer [] res = Goldbach.keySet().toArray(new Integer [0]);
		Arrays.sort(res);
		for(int i:res) {
			if(i<=n) {
				System.out.println(i+Goldbach.get(i));
			}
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
