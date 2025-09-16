package P2615;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StreamTokenizer;

public class Main {
	public static void main(String args[]) throws IOException{
		Read in = new Read();
		int n=in.nextInt(),i=2;
		int [][] imf = new int [n*n+1][2];
		int [][] N = new int [n][n];
		imf[1][0]=0;
		imf[1][1]=n/2;
		N[imf[1][0]][imf[1][1]]=1;
		while(i<=n*n) {
			int l=N.length;
			if(imf[i-1][0]==0 && imf[i-1][1]!=l-1) {
				imf[i][0]=l-1;
				imf[i][1]=imf[i-1][1]+1;
			}else if(imf[i-1][0]!=0 && imf[i-1][1]==l-1) {
				imf[i][0]=imf[i-1][0]-1;
				imf[i][1]=0;
			}else if(imf[i-1][0]==0 && imf[i-1][1]==l-1) {
				imf[i][0]=imf[i-1][0]+1;
				imf[i][1]=imf[i-1][1];
			}else if(imf[i-1][0]!=0 && imf[i-1][1]!=l-1) {
				if(N[imf[i-1][0]-1][imf[i-1][1]+1]==0) {
					imf[i][0]=imf[i-1][0]-1;
					imf[i][1]=imf[i-1][1]+1;
				}else {
					imf[i][0]=imf[i-1][0]+1;
					imf[i][1]=imf[i-1][1];
				}
			}
			N[imf[i][0]][imf[i][1]]=i;
			++i;
		}
		for(int [] c:N) {    
			for(int x:c) {
				System.out.print(x+" ");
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
