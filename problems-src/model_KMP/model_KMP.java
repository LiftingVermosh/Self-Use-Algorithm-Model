package model_KMP;

import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.Scanner;

public class model_KMP {
	public static void main(String [] args) {
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Scanner in = new Scanner(System.in);
		String mainString = in.nextLine(), pattern = in.nextLine();
		int [] next = initNext(pattern);
		int res = kmp(mainString, pattern);
		pw.println(res);
		for(int i:next) {
			pw.print(i);
		}
		pw.flush();
		in.close();
	}
	/* @method:initNext   next数组初始化
	 * next数组的本质为寻找子串中前后缀相同的长度，即：
	 * next[j - 1]的值为a，则a表示:
	 * 	subString(pattern[0, a-1]) == subString(pattern[j-a+1, j])
	 */
	public static int [] initNext(String pattern) {
		int l = pattern.length();
		int [] next = new int [l];
		next[0] = 0;
		int j = 0;
		// Core:pattern串的最长前后缀的匹配
		for(int i = 1; i < l; ++i) {
			// 递归思想：若当前字符不匹配，则从其左边第一个字符跳跃式找起——
			// 若前跳仍不匹配，则回跳至当前字符左边一个字符的最长前缀位置直至找到或没有next[j - 1] = -1
			while(j > 0 && pattern.charAt(i) != pattern.charAt(j)) {
				j = next[j - 1];
			}
			// 匹配则长度+1
			if(pattern.charAt(i) == pattern.charAt(j)) {
				++j;
			}
			// 更新结果
			next[i] = j;
		}
		return next;
	}
	/* KMP:当前字符相同则同时递增主串与模式串，不同则模式串回退至最小主串匹配数(即 next[j - 1]) */
	public static int kmp(String mainString,String targetString) {
		// 参数检查
		if(mainString == null || targetString == null || targetString.length() == 0) {
			return -1;
		}
		// next数组初始化
		int [] next = initNext(targetString);
		int i = 1, j = 0;
		// 注意指针i永不回退
		while(i < mainString.length() && j < targetString.length()) {
			if(j == 0 || targetString.charAt(j) == mainString.charAt(i)) {
				++i;
				++j;
			}else {
				// 不匹配则模式串指针回退
				j = next[j - 1];
			}
		}
		//返回结果
		if(j == targetString.length()) {
			return i-j+1;
		}else {
			return -1;
		}
	}
}
