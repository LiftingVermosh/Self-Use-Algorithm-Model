package P5732;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StreamTokenizer;


public class Main {
	public static void main(String main[]) throws IOException{
		Read in = new Read();
		int n = in.nextInt();
		int [][] tri = new int [n+1][n+1];
		tri[0][0]=1;
		for(int i=1;i<=n;i++) {
			tri[i][0]=1;
			for(int j=1;j<i;j++) {
				tri[i][j]=tri[i-1][j-1]+tri[i-1][j];
			}
		}
		for(int i=0;i<=n;i++) {
			for(int j=0;j<i;j++) {
				System.out.print(tri[i][j]+" ");
			}
			if(i>0) {
				System.out.println();
			}
		}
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
