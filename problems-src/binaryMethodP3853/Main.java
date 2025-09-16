package binaryMethodP3853;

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
        int l=in.nextInt(),n=in.nextInt(),k=in.nextInt(),res=0;
        int [] dis =new int [n+2];
        if(l==0) {
        	pw.println(0);
        	pw.flush();
        	return;
        }
        dis[0]=0;
        for(int i=1;i<=n;++i) {
        	dis[i]=in.nextInt();
        }
        dis[n+1]=l;
        res=binaryFindMinHollownessIndex(dis, l, k);
        pw.println(res);
        in.close();
        pw.flush();
    }
    
    public static int binaryFindMinHollownessIndex
    (int [] dis,int maxDis,int mostDivsion) {
    	int l=1,r=maxDis,mid=0,dif=0,n=dis.length,curDivsion=0,res=0;
    	while(l<=r) {
    		mid=l+(r-l)/2;
    		curDivsion=0;
    		for(int i=1;i<n;++i) {
    			dif=dis[i]-dis[i-1];
    			if(dif>mid) {
    					curDivsion+=dif%mid!=0?dif/mid:(dif/mid-1);
    			}
    		}
//    		System.out.println("l="+l+",r="+r+",mid="+mid+",dif="+dif+",cur="+curDivsion);
    		if(curDivsion>mostDivsion) {
    			l=mid+1;
    		}else {
    			res=mid;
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