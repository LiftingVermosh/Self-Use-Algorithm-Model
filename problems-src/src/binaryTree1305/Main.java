package binaryTree1305;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {
	public static int n;
	public static char [][] graph;
	public static StringBuffer str = new StringBuffer();
	public static void main(String [] args)throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Scanner in = new Scanner(System.in);
		n = in.nextInt();
		in.nextLine();
		graph = new char [n][3];
		for(int i=0;i<n;++i) {
			graph[i]=in.nextLine().toCharArray();
		}
		
		backTracking(graph[0][0]);
		
		pw.println(str.toString());
		in.close();
		pw.flush();
	}
	
	public static void backTracking(char c) {
		if(c=='*') {
			return ;
		}
		str.append(c);
		for(int i=0;i<n;++i) {
			if(graph[i][0]==c) {
				backTracking(graph[i][1]);
				backTracking(graph[i][2]);
			}
		}
	}
}