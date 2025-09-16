package greedyP1106;

import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {
	public static void main(String [] args) {
		Scanner in = new Scanner(System.in);
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		String string = in.nextLine();
		int x =in.nextInt(),count=0,x0=x,j=0;
		in.close();
		char [] c =string.toCharArray();
		for(char i:c) {
			if(i!='0') {
				++count;
			}
		}
		if(count==x) {
			pw.println("0");
			pw.flush();
			return;
		}
		StringBuffer str = new StringBuffer();
		for(;j<c.length;++j) {
			if(c[j]=='0') {
				x=x-j>0?x-j:x;
				break;
			}
		}
		if(x!=x0) {
			while(c[j]=='0') {
				++j;
			}
			for(;j<c.length-1;++j) {
				if(c[j]==' ') {
					continue;
				}
				if(x>0 && c[j]>c[j+1]) {
					--x;
					continue;
				}else {
					str.append(c[j]);
				}
			}
			str.append(c[c.length-1]);
			pw.print(str.toString());
			pw.flush();
			return;
		}else {
			for(int i=1;i<c.length-1;++i) {
				if(c[i]==' ') {
					continue;
				}
				if(x>0 && c[i]>c[i+1]) {
					--x;
					continue;
				}else {
					str.append(c[i]);
				}
			}
			str.append(c[c.length-1]);
			pw.print(str.toString());
			pw.flush();
		}
	}
}
