package stringP3375;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
	public static void main(String [] args) throws IOException {
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Scanner in = new Scanner(System.in);
		String mainString = in.nextLine(), pattern = in.nextLine();
		int [] next = initNext(pattern);
		ArrayList<Integer> res = kmp(mainString, pattern);
		for(int i = 0; i < res.size(); ++i) {
			pw.println(res.get(i));
		}
		for(int i:next) {
			pw.print(i+" ");
		}
		pw.flush();
		in.close();
	}
	
	public static int [] initNext(String pattern) {
		int i = 1, j = 0, l = pattern.length();
		int [] next = new int [l];
		next[0] = 0;
		while(i < l) {
			while(j > 0 && pattern.charAt(i) != pattern.charAt(j)) {
				j = next[j - 1];
			}
			if(pattern.charAt(i) == pattern.charAt(j)) {
				++j;
			}
			next[i++] = j;
		}
		return next;
	}
	
	public static ArrayList<Integer> kmp(String mainString,String pattern) {
		ArrayList<Integer> res = new ArrayList<Integer>();
		int [] next = initNext(pattern);
		int p = 0, i = 0, j = 0, l = pattern.length();
		while(i < mainString.length()) {
			// System.out.println("i="+i+",j="+j);
			if(j == 0 || mainString.charAt(i) == pattern.charAt((j))) {
				++i;
				++j;
			}else {
				j = next[j - 1];
			}
			if(j == l) {
				res.add(i-j+1);
				j = next[j - 1]; 
			}
		}
		return res;
	}
}
