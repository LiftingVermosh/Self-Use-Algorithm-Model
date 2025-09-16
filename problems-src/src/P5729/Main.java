package P5729;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StreamTokenizer;
import java.util.Arrays;

public class Main {

	public static void main(String[] args) throws IOException {
		// TODO 自动生成的方法存根
		Read in = new Read();
		int w,x,h,q,left=0;
		w=in.nextInt();
		x=in.nextInt();
		h=in.nextInt();
		q=in.nextInt();
		int [][] action = new int [q][6];
		int [][][] square= new int [w][x][h];
		for(int [][] i:square) {
			for(int [] j:i) {
				Arrays.fill(j,1);
			}
		}
		for(int i=0;i<q;i++) {
			for(int j=0;j<6;j++) {
				action[i][j]=in.nextInt()-1;
			}
			for(int a=action[i][0];a<=action[i][3];a++) {
				for(int b=action[i][1];b<=action[i][4];b++) {
					for(int c=action[i][2];c<=action[i][5];c++) {
						square[a][b][c]=0;
					}
				}
			}
		}
		for(int [][] i:square) {
			for(int [] j:i) {
				for(int l:j) {
					left+=l;
				}
			}
		}
		System.out.println(left);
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
