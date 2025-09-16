package basicMathProblemP1246;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {
	public static void main(String [] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Scanner in = new Scanner(System.in);
		char [] c = in.nextLine().toCharArray();
		long res=0L;
		int i=0;
		for(;i<c.length-1;++i) {
			res +=(26-i)*(c[i]-'a'+1); 
		}
		res+=c[c.length-1]-('a'+c.length);
		pw.println(res);
		in.close();
		pw.flush();
	}
}
