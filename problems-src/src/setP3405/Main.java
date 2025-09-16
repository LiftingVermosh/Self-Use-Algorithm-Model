package setP3405;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

public class Main {
	public static void main(String [] args)throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Scanner in = new Scanner(System.in);
		int n = in.nextInt(),i=0,res=0;
		in.nextLine();
		int [][] connections = new int [1000][1000];
		while(i<n) {
			String str = in.nextLine();
			String [] cityAndStateStrings = str.split(" ");
			String c = cityAndStateStrings[0].substring(0, 2);
			String s= cityAndStateStrings[1];
			int nc=hashFunction(c),ns=hashFunction(s);
			if(nc==ns) {
				++i;
				continue;
			}
			++connections[nc][ns];
			res+=connections[ns][nc];
			++i;
		}
		pw.println(res);
		in.close();
		pw.flush();
	}
	
	public static int hashFunction(String s) {
		int ans=0;
		for(int i=0;i<2;++i) {
			ans=(ans*26+(s.charAt(i)-'A'))%(int)(2e5);
		}
		return ans;
	}
}
