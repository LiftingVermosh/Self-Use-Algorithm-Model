package P2911;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StreamTokenizer;

public class Main {
	public static void main(String args[]) throws IOException{
		Read in = new Read();
		int n=in.nextInt();
		int [][] arr = new int [n][n];
		int cur=0,N=n,i,j;
		while(n>=0) {
			//right	
			i=N-n;
			for(j=N-n;j<n-1;j++) {
				arr[i][j]=++cur;
			}
			//down
			j=n-1;
			for(;i<n-1;i++) {
					arr[i][j]=++cur;
			}
			//left
			i=n-1;
			for(;j>N-n;j--) {
				arr[i][j]=++cur;
			}
			//up
			j=N-n;
			for(;i>N-n;i--) {
				arr[i][j]=++cur;
			}
			n--;
		}
		if(N%2==1) {
			arr[N/2][N/2]=N*N;
		}
		for(int [] r:arr) {
			for(int k:r) {
				if(k<10) {
					System.out.print("  "+k);
				}else {
					System.out.print(" "+k);
				}
			}
			System.out.println();
		}
		in.close();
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
