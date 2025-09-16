package binaryTreeP1229;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {
	public static void main(String [] args)throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Scanner in = new Scanner(System.in);
		String s1=in.nextLine(),s2=in.nextLine();
		int ans=0;
		for(int i=0;i<s1.length()-1;++i) {
			for(int j=1;j<s2.length();++j) {
				if(s1.charAt(i)==s2.charAt(j) && s1.charAt(i+1)==s2.charAt(j-1)) {
					++ans;
				}
			}
		}
		pw.println(1<<ans);
		in.close();
		pw.flush();
	}
}
