package P1047;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StreamTokenizer;
import java.util.Arrays;

public class Main {

	public static void main(String[] args) throws IOException {
		// TODO 自动生成的方法存根
		Read in = new Read();
		int l=in.nextInt();
		int m=in.nextInt();
		int [] trees= new int [l+1];
		int i=0,sum=0;
		Arrays.fill(trees,1);;
		while(i<m) {
			int u=in.nextInt();
			int v=in.nextInt();
			for(;u<=v;u++) {
				if(trees[u]==0) {
					continue;
				}
				trees[u]=0;
			}
			i++;
		}
		for(int j:trees) {
			if(j!=0) {
				++sum;
			}
		}
		System.out.println(sum);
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
