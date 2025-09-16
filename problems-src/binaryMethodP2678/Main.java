package binaryMethodP2678;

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
        int l=in.nextInt(),n=in.nextInt(),m=in.nextInt(),
        		res=0;
        int [] stones = new int [n+1];
        if(n==0) {
        	pw.println(l);
        	pw.flush();
        	return;
        }
        stones[0]=in.nextInt();
        for(int i=1;i<n;++i) {
        	stones[i]=in.nextInt();
        }
        stones[n]=l;
        res = binaryFindMaxJumpDistance(stones,stones[n],m);
        pw.println(res);
        in.close();
        pw.flush();
    }
    
    public static int binaryFindMaxJumpDistance(int [] dis, int maxJumpDis, int moveTimes) {
        int l=1,r=maxJumpDis,mid=0,res=0,
        		i=0,p=0,n=dis.length,curTimes = 0;
        while(l<=r) {
            mid = l+(r-l)/2;
//            System.out.println("l="+l+",r="+r+",mid="+mid);
            for(i=0,curTimes=0,p=-1;i<n;++i) {
                if(p>=0 && dis[i]-dis[p]<mid) {
                    ++curTimes;
//                    System.out.println("i="+i+",p="+p+",curTimes="+curTimes);
                }else {
                	p=i;
                }
            }
            if(curTimes<moveTimes) {
            	res=mid;
                l=mid+1;
            }else {
                r=mid-1;
            }
        }
        return res;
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