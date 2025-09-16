package violent.enumeration.P1618;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO 自动生成的方法存根
		Scanner in = new Scanner(System.in);
		int A=in.nextInt(),B=in.nextInt(),C=in.nextInt();
		in.close();
		StringBuffer str = new StringBuffer();
		 ArrayList<String> res= new ArrayList<String>();
		HashSet<Integer> set = new HashSet<Integer>();
		for(int i=1;i<=9/C;++i) {
			for(int j=1;j<=9;++j) {
				if(j==i) {
					continue;
				}
				for(int k=1;k<=9;++k) {
					if(k==i || k==j) {
						continue;
					}
					set.clear();
					set.add(i);
					set.add(j);
					set.add(k);
					int ans = i*100+j*10+k;
					int ansB=ans*B;
					set.add(ansB/100);
					set.add(ansB%100/10);
					set.add(ansB%10);
					int ansC=ans*C;
					if(ansC>987) {
						set.clear();
						continue;
					}
					set.add(ansC/100);
					set.add(ansC%100/10);
					set.add(ansC%10);
					if(set.size()==9 && !set.contains(0)) {
						str.append(ans);
						str.append(' ');
						str.append(ansB);
						str.append(' ');
						str.append(ansC);
						res.add(str.toString());
						str.delete(0, str.length());
					}
				}
			}
		}
		if(res.size()==0) {
			System.out.println("No!!!");
		}
		for(String s:res) {
			System.out.println(s);
		}
	}

}
