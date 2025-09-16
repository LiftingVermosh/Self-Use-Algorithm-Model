package binaryMethodP1182;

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
        int n=in.nextInt(),m=in.nextInt(),res=0,max=0,sum=0;
        int [] nums = new int [n];
        for(int i=0;i<n;++i) {
        	nums[i]=in.nextInt();
        	max=Math.max(max, nums[i]);
        	sum+=nums[i];
        }
        res=binaryFindMaxArraySum(nums,max,sum,m);
        pw.println(res);
        in.close();
        pw.flush();
    }
    
    public static int binaryFindMaxArraySum(int [] nums,int maxValue,int totalValue,int mostDivsion) {
    	int l=maxValue,r=totalValue,mid=0,n=nums.length;
    	while(l<=r) {
    		mid=l+(r-l)/2;
    		int ans=0,i=0,curDivsion=1;
//    		System.out.println("l="+l+",r="+r+",mid="+mid);
    		for(;i<n;++i) {
    			if(ans+nums[i]<=mid) {
    				ans+=nums[i];
    			}else {
//    	    		System.out.println("i="+(i+1)+",curdiv="+curDivsion);
    				++curDivsion;
    				ans=nums[i];
    			}
    		}
//    		System.out.println("curdiv="+curDivsion);
    		if(curDivsion>mostDivsion) {
    			l=mid+1;
    		}else if(curDivsion<=mostDivsion){
    			r=mid-1;
    		}
    	}
    	return l;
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
