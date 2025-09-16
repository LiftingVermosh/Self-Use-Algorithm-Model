package P1319;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StreamTokenizer;
import java.util.Arrays;

public class Main {

	public static void main(String[] args) throws IOException{
		// TODO 自动生成的方法存根
		Read in = new Read();
		int n =in.nextInt();
		int [][] sqr = new int [n][n];
		int loc=0,oe=0;
		while(loc<n*n) {
			int num = in.nextInt();
			while(num-->0) {
				if(oe%2==0) {
					sqr[loc/n][loc%n]=0;
				}else {
					sqr[loc/n][loc%n]=1;
				}
				++loc;
			}
			oe=++oe%2;
		}
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				System.out.print(sqr[i][j]);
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