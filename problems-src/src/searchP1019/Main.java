package searchP1019;


import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
	public static int n,res=Integer.MIN_VALUE;
	public static char startLetter;
	public static String [] wordList;
	public static int [] usedTimes;
	public static boolean [] curCanBeUsed;
	public static int [][] overlapPartLengthForEachWords;
	public static StringBuffer str = new StringBuffer();
	public static void main(String[] args) throws IOException {
	    PrintWriter pw = new PrintWriter
	    		(new OutputStreamWriter(System.out));
	    Scanner in = new Scanner(System.in);
	    n=in.nextInt();
	    in.nextLine();
	    wordList = new String [n];
	    usedTimes = new int [n];
	    Arrays.fill(usedTimes,0);
	    curCanBeUsed = new boolean [n];
	    overlapPartLengthForEachWords = new int [n][n];
	    for(int i=0;i<n;++i) {
	    	wordList[i]=in.nextLine();
	    }
	    startLetter=in.next().charAt(0);
	    for(int i=0;i<n;++i) {
	    	for(int j=0;j<n;++j) {
	    		overlapPartLengthForEachWords[i][j]=findOverlapPartLength(wordList[i],wordList[j]);
	    	}
	    }
	    for(int i=0;i<n;++i) {
	    	str.delete(0, str.length());
	    	if(wordList[i].charAt(0)==startLetter) {
				++usedTimes[i];
	    		str.append(wordList[i]);
	    		dfs(wordList[i],i);
	    	}
	    	--usedTimes[i];
	    }
	    pw.println(res);
		in.close();
	    pw.flush();
    }
	
	public static void dfs(String startWord,int curWordIndex) {
		Arrays.fill(curCanBeUsed,true);
		boolean hasNext=false;
		for(int i=0;i<n;++i) {
			if(usedTimes[i]==2 || overlapPartLengthForEachWords[i][curWordIndex]<=0) {
				curCanBeUsed[i]=false;
				continue;
			}
				hasNext=true;
		}
		if(!hasNext) {
			int r0=res;
			res=Math.max(res, str.toString().length());
			return;
		}
		for(int i=0;i<n;++i) {
			if(usedTimes[i]==2 || overlapPartLengthForEachWords[i][curWordIndex]<=0) {
				continue;
			}
			++usedTimes[i];
//			System.out.println(str.toString()+"+"+wordList[i].substring(overlapPartLengthForEachWords[i][curWordIndex])+" "+wordList[i]);
			str.append(wordList[i].substring(overlapPartLengthForEachWords[i][curWordIndex]));
			dfs(startWord, i);
			str.delete(str.length()-(wordList[i].length()-overlapPartLengthForEachWords[i][curWordIndex]), str.length());
//			System.out.println(str.toString());
			--usedTimes[i];
		}
	}
	
	public static int findOverlapPartLength(String curWord, String targetWord) {
		// TODO 自动生成的方法存根
		int cl=curWord.length(),tl=targetWord.length();
		int l=0;
		if(curWord.equals(targetWord)) {
			l=cl-1;
		}else {
			l=Math.min(cl,tl);
		}
		int res=Integer.MAX_VALUE;
	    for (int i=l;i>0;--i) {
	        boolean isOverlap=true;
	        for (int j=0;j<i;++j) {
	            if (curWord.charAt(j) != targetWord.charAt(tl-i+j)) {
	                isOverlap = false;
	                break;
	            }
	        }
	        if (isOverlap) {
	            res=Math.min(res, i);
	        }
	    }
	    return res==Integer.MAX_VALUE?-1:res;
	}
}
