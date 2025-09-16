package setP3370.HashFunction;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
	public static final int HASHCOUNT = 131;
	public static long [] Hash;
	public static void main(String [] args)throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Scanner in = new Scanner(System.in);
		int n=in.nextInt(),p=0,res=1,j=0;
		in.nextLine();
		Hash = new long[n];
		while(j<n) {
			String s = in.nextLine();
			int ans = 0;
			for(int i=0;i<s.length();++i) {
				ans=(ans*HASHCOUNT+s.charAt(i))%(int)(1e9+7)+9973;
			}				
			Hash[p++]=ans;
			++j;
		}
		Arrays.sort(Hash);
		for(int i=1;i<n;++i) {
			if(Hash[i]!=Hash[i-1]) {
				++res;
			}
		}
		pw.println(res);
		in.close();
		pw.flush();
	}
}
