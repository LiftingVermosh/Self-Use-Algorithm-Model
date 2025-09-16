package stringP4391;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
	public static void main(String [] args) throws IOException {
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Scanner in = new Scanner(System.in);
		int i = 0, n = in.nextInt(), resN = 0;
		in.nextLine();
		String mainString = in.nextLine();
		while(i<n) {
			if(mainString.charAt(0) != mainString.charAt(i+1)) {
				continue;
			}
			String pattern = mainString.substring(0, i+1);
			ArrayList<Integer> res = kmp(mainString, pattern);
			if(pattern.length()*res.size() == mainString.length()) {
				resN = res.size();
				break;
			}
			++i;
		}
		pw.println(resN);
		pw.flush();
		in.close();
	}
	
	public static int [] initNext(String pattern) {
		int i = 1, j = 0, l = pattern.length();
		int [] next = new int [l];
		next[0] = 0;
		while(i < l) {
			while(j > 0 && j < pattern.length()-1 && pattern.charAt(i) != pattern.charAt(j)) {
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
		int i = 0, j = 0, l = pattern.length();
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
