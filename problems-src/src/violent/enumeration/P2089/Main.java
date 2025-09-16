package violent.enumeration.P2089;

/*
 * 题目相当于将所给数字分解成任一项不大于3、连续10项的多项式全排列
 * 基于dfs爆搜即可
 * 递归条件为剩余配料g重=0且cur项数达到10
 */

import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO 自动生成的方法存根
		Scanner in = new Scanner(System.in);
		PrintWriter pr = new PrintWriter(new OutputStreamWriter(System.out));
		int n = in.nextInt();
		in.close();
		
		//配料小于10g及大于30g必定不满足（话说为什么我第一次不看题像模像样打个No Solution（划掉））
		if(n<10 || n>30) {
			System.out.println("0");
			return;
		}
		
		LinkedList<LinkedList<Integer>> res = new LinkedList<LinkedList<Integer>>();	//结果总矩阵
		LinkedList<Integer> cur = new LinkedList<Integer>();							//单结果列表
		
		//直接爆搜
		res=dfs(n,cur,res);
		
		//lambda重写集合排序
		Collections.sort(res,(LinkedList<Integer> o1,LinkedList<Integer> o2)->{
			String str1=o1.toString();
			String str2=o2.toString();
			str1=str1.replaceAll("\\[|]","");
			str2=str2.replaceAll("\\[|]","");
			return str1.compareTo(str2);
		});
		
		//有解输出部分
		System.out.println(res.size());
		for(LinkedList<Integer> list:res) {
			for(int i:list) {
				System.out.print(i+" ");
			}
			System.out.println();
		}
		
		pr.flush();
	}
	
	private static LinkedList<LinkedList<Integer>> dfs(int n,LinkedList<Integer> cur,LinkedList<LinkedList<Integer>> res) {
		// TODO 自动生成的方法存根
		if(n==0 && cur.size()==10) {
			res.add(new LinkedList<Integer>(cur));
			return res;
		}
		for(int i=1;i<=3;++i) {
			if(n-i>=0 && cur.size()<=10) {
				cur.add(i);
				dfs(n-i,cur,res);
				cur.removeLast();
			}
		}
		return res;
	}
}
