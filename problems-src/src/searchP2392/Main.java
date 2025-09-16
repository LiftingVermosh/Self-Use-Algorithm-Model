package searchP2392;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        PrintWriter pw = new PrintWriter
        		(new OutputStreamWriter(System.out));
        Read in = new Read();
        int s1=in.nextInt(),s2=in.nextInt(),
        	s3=in.nextInt(),s4=in.nextInt(),
        	res=0,a=0,b=0,c=0,d=0;
        int [] A=new int [s1],B=new int [s2],
        	   C=new int [s3],D=new int [s4];
    	for(int i=0;i<s1;++i) {
    		A[i]=in.nextInt();
    		a+=A[i];
    	}
    	for(int i=0;i<s2;++i) {
    		B[i]=in.nextInt();
    		b+=B[i];
    	}
    	for(int i=0;i<s3;++i) {
    		C[i]=in.nextInt();
    		c+=C[i];
    	}
    	for(int i=0;i<s4;++i) {
    		D[i]=in.nextInt();
    		d+=D[i];
    	}
    	res+=findMinDepletedTime(A,a);
    	res+=findMinDepletedTime(B,b);
    	res+=findMinDepletedTime(C,c);
    	res+=findMinDepletedTime(D,d);
    	pw.println(res);
    	in.close();
        pw.flush();
    }
    
    public static int findMinDepletedTime(int [] preTimes,int totalTimes) {
    	if(preTimes.length==1) {
    		return preTimes[0];
    	}
    	int [] dp = new int[totalTimes];
    	for(int i:preTimes) {
    		for(int j=totalTimes/2;j>=i;--j) {
    				dp[j]=Math.max(dp[j],dp[j-i]+i);
    		}
    	}
    	return Math.max(dp[totalTimes/2],totalTimes-dp[totalTimes/2]);
    }
    
	public static class Read {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer tk = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));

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