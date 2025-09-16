package searchP1101;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
	public static final String TARGET_STRING = "yizhong";
	public static final int l=TARGET_STRING.length();
	public static int n;
	public static final int [][] Actions = {{0,1},{0,-1},{1,0},{-1,0},{1,1},{1,-1},{-1,1},{-1,-1}};
	public static char [][] letterMatrix;
	public static boolean [][] hasToChange;
	public static void main(String[] args) throws IOException {
	    PrintWriter pw = new PrintWriter
	    		(new OutputStreamWriter(System.out));
	    Scanner in = new Scanner(System.in);
	    n=in.nextInt();
	    in.nextLine();
	    letterMatrix = new char [n][n];
	    hasToChange = new boolean [n][n];
	    for(int i=0;i<n;++i) {
	    	String row = in.nextLine();
	    	letterMatrix[i]=row.toCharArray();
	    	Arrays.fill(hasToChange[i], true);
	    }
	    for(int i=0;i<n;++i) {
	    	for(int j=0;j<n;++j) {
	    	    dfs(i,j,0,l,0,0,false);
//	    		try {
//		    	    dfs(i,j,0,l,0,0,false);
//	    		}catch(ArrayIndexOutOfBoundsException e) {
//	    			pw.println(i+" "+j);
//	    		}
	    	}
	    }
	    for(int i=0;i<n;++i) {
	    	for(int j=0;j<n;++j) {
	    		if(hasToChange[i][j]) {
	    			letterMatrix[i][j]='*';
	    		}
	    		pw.print(letterMatrix[i][j]);
	    	}
	    	pw.println();
	    }
	    
		in.close();
	    pw.flush();
    }
	
	public static void dfs(int curX,int curY,
			int curSize,int targetSize,
			int curDirX,int curDirY,boolean oneDirectionSearch) {
		if(curSize+1==targetSize) {
			hasToChange[curX][curY]=false;
			for(int i=0,j=0;Math.abs(i)<l && Math.abs(j)<l;i+=curDirX,j+=curDirY) {
				hasToChange[curX-i][curY-j]=false;
			}
			return;
		}
		if(oneDirectionSearch) {
			int nextX=curX+curDirX,nextY=curY+curDirY;
			if(nextX<0 || nextY<0 || nextX>=n || nextY>=n 
					   || letterMatrix[nextX][nextY]!=TARGET_STRING.charAt(curSize+1)) {
				return;
			}
			dfs(nextX, nextY, curSize+1, targetSize, curDirX, curDirY, oneDirectionSearch);
		}else {
			for(int [] a:Actions) {
				int nextX=curX+a[0],nextY=curY+a[1];
				if(nextX<0 || nextY<0 || nextX>=n || nextY>=n 
						   || letterMatrix[nextX][nextY]!=TARGET_STRING.charAt(curSize+1)) {
					continue;
				}
				oneDirectionSearch=true;
				dfs(nextX, nextY, curSize+1, targetSize, a[0], a[1], oneDirectionSearch);
				oneDirectionSearch=false;
			}
		}
	}
	
}