package P2141;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StreamTokenizer;
import java.util.*;

public class Main {
	public static void main(String args[]) throws IOException{
		Read in = new Read();
		int n=in.nextInt();
		int m=in.nextInt();
		int res=Integer.MAX_VALUE,i=0,slow=0,fast=m-1,ans=0;
		int [] arr =new int[n];
		while(i<n) {
			arr[i++]=in.nextInt();
		}
		if(n<1) {
			System.out.println(0);
			return;
		}
		if(n<=m) {
			res=0;
			for(int j:arr) {
				res+=j;
			}
			System.out.println(res);
			return;
		}
		for(i=slow;i<=fast;i++) {
			ans+=arr[i];
		}
		for(;fast<n-1;) {
			ans-=arr[slow++];
			ans+=arr[++fast];
			res=Math.min(res,ans);
		}
		in.close();
		System.out.println(res);
	}
    public static class Read{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer tk = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
        public int nextInt()throws IOException {
            tk.nextToken();
            return (int)tk.nval;
        }
        public long nextLong()throws IOException {
            tk.nextToken();
            return (long)tk.nval;
        }
        public double nextDouble()throws IOException {
            tk.nextToken();
            return (double)tk.nval;
        }
        public void close()throws IOException {
            br.close();
        }
    }
}
