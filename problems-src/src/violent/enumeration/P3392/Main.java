package violent.enumeration.P3392;

import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {
	public static void main(String[] args){
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Scanner in = new Scanner(System.in);
		int n=in.nextInt(),m=in.nextInt(),res=Integer.MAX_VALUE;
		in.nextLine();
//		char [][] mar = new char [n][m];
		int [][] color = new int [n][3];
		for(int i=0;i<n;i++) {
			char [] s = in.nextLine().toCharArray();
			for(char c:s) {
				if(c=='W') {
					++color[i][0];
				}else if(c=='B') {
					++color[i][1];
				}else {
					++color[i][2];
				}
			}
		}
		int i=0,j=0,ans=0;
		for(i=0;i<n-2;++i) {
			ans=0;
			for(j=i+1;j<n-1;++j) {
				for(int a=0;a<=i;++a) {
					ans+=color[a][1]+color[a][2];
				}
				for(int b=i+1;b<=j;++b) {
					ans+=color[b][0]+color[b][2];
				}
				for(int c=j+1;c<n;++c) {
					ans+=color[c][1]+color[c][0];
				}
				res=Math.min(res, ans);
			}
		}
		pw.println(res);
		in.close();
		pw.flush();
	}
}