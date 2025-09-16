package FunctionP5741;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO 自动生成的方法存根
		Scanner inScanner = new Scanner(System.in);
		int n = inScanner.nextInt(),i=0;
		StringBuffer str = new StringBuffer();
		inScanner.nextLine();
		String[] nameStrings = new String [n];
		ArrayList<String> res = new ArrayList<String>();
		int [][] scores= new int [n][4];
		while(i<n) {
			nameStrings[i]=inScanner.next();
			scores[i][0]=inScanner.nextInt();
			scores[i][1]=inScanner.nextInt();
			scores[i][2]=inScanner.nextInt();
			scores[i][3]=scores[i][0]+scores[i][1]+scores[i][2];
			++i;
		}
		for(i=0;i<n-1;i++) {
			for(int j=i+1;j<n;j++) {
				str.delete(0, str.length());
				if(Math.abs(scores[i][0]-scores[j][0])<=5 && Math.abs(scores[i][1]-scores[j][1])<=5 && Math.abs(scores[i][2]-scores[j][2])<=5 && Math.abs(scores[i][3]-scores[j][3])<=10) {
					res.add(str.append(nameStrings[i]+" "+nameStrings[j]).toString());
				}
			}
		}
		for(String x:res) {
			System.out.println(x);
		}
	}
}
