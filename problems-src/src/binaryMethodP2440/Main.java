package binaryMethodP2440;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.Arrays;


public class Main {
    public static void main(String[] args) throws IOException {
        PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
        Read in = new Read();
        int n=in.nextInt(), m=in.nextInt();
        int [] trees = new int [n];
        long ans=0L;
        for(int i=0;i<n;++i) {
        	trees[i]=in.nextInt();
        	ans+=trees[i];
        }
        if(ans/m==0) {
        	pw.println(0);
        	pw.flush();
        	return;
        }
        Arrays.sort(trees);
        int r=trees[n-1],l=1;
        long res=0L;
        res=findLargestLength(trees, l, r, m);
        pw.println(res);
        in.close();
        pw.flush();
    }
    
    public static long findLargestLength(int[] trees,int l,int r,int target) {
        int mid=l+(r-l)/2,n=trees.length;
        long ans=0L;
    	while(l<=r) {
        	mid=l+(r-l)/2;
            for(int i=n-1;i>=0 &&trees[i]>mid;--i) {         	
            	ans+=trees[i]/mid; 
            }
            if(ans>target) {
            	l=mid+1;
            }else if(ans<target){
            	r=mid-1;
            }else {
            	return mid;
            }
        	ans=0;
        }
    	return l-1;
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
