package P1789;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StreamTokenizer;
import java.util.Arrays;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) throws IOException{
		// TODO 自动生成的方法存根
		Scanner in = new Scanner(System.in);
		int n = in.nextInt();
		int[][] pos = new int[n+1][n+1];
		for(int i=0;i<=n;i++) {
			for(int j=0;j<=n;j++) {
				pos[i][j]=-1;
			}
		}
		int m = in.nextInt();
		int k = in.nextInt();
		int res=0;
		while(m-->0) {
			int x = in.nextInt();
			int y= in.nextInt();
			++pos[y][x];
			++pos[Math.max(0, y-1)][x];++pos[Math.max(0, y-2)][x];
			++pos[Math.min(n,y+1)][x];++pos[Math.min(n,y+2)][x];
			++pos[y][Math.max(0, x-1)];++pos[y][Math.max(0, x-2)];
			++pos[y][Math.min(n,x+1)];++pos[y][Math.min(n,x+2)];
			++pos[Math.max(0, y-1)][Math.max(0, x-1)];
			++pos[Math.max(0, y-1)][Math.min(n,x+1)];
			++pos[Math.min(n,y+1)][Math.max(0, x-1)];
			++pos[Math.min(n,y+1)][Math.min(n,x+1)];
		}
		while(k-->0) {
			int x = in.nextInt();
			int y= in.nextInt();
			for(int i=Math.max(0, x-2);i<Math.min(n,x+2);i++) {
				for(int j=Math.max(0, y-2);i<Math.min(n,y+2);j++) {
					++pos[j][i];
				}
			}
		}
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n;j++) {
				if(pos[i][j]==-1) {
					++res;
				}
			}
		}
		System.out.println(res);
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
