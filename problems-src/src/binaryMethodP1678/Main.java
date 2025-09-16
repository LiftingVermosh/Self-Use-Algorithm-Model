package binaryMethodP1678;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.Arrays;

public class Main {
    public static int a, b, c, d;

    public static void main(String[] args) throws IOException {
        PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
        Read in = new Read();
        int n=in.nextInt(),m=in.nextInt();
        int [] preScores = new int [m];
        int [] rateLines = new int [n];
        long res=0L;
        for(int i=0;i<n;++i) {
        	rateLines[i]=in.nextInt();
        }
        for(int i=0;i<m;++i) {
        	preScores[i]=in.nextInt();
        }
        Arrays.sort(rateLines);
        for(int i=0;i<m;++i) {
        	int index=binarySearchNearestHighRateLines(rateLines,preScores[i]);
        	if(index!=0) {
            	res+=Math.abs(rateLines[index]-preScores[i])<Math.abs(rateLines[index-1]-preScores[i])?
            			Math.abs(rateLines[index]-preScores[i]):Math.abs(rateLines[index-1]-preScores[i]);
        	}else {
        		res+=rateLines[index]-preScores[i];
        	}
        }
        pw.println(res);
        in.close();
        pw.flush();
    }

	private static int binarySearchNearestHighRateLines(int[] rateLines, int target) {
		// TODO 自动生成的方法存根
		int l=0,r=rateLines.length,mid=0;
		while(l<=r) {
			mid =l+(r-l)/2;
			if(rateLines[mid]<target) {
				l=mid+1;
			}else if(rateLines[mid]>target){
				r=mid-1;
			}else {
				return mid;
			}
		}
		return l<rateLines.length?l:(rateLines.length-1);
	}

	public static class Read {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer tk = new StreamTokenizer(br);

        public int nextInt() throws IOException {
            tk.nextToken();
            return (int) tk.nval;
        }

        public long nextLong() throws IOException {
            tk.nextToken();
            return (long) tk.nval;
        }

        public double nextDouble() throws IOException {
            tk.nextToken();
            return (double) tk.nval;
        }

        public void close() throws IOException {
            br.close();
        }
    }
}
