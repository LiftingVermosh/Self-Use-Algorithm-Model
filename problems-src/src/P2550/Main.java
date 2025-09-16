package P2550;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StreamTokenizer;
import java.util.HashSet;


public class Main {

	public static void main(String[] args) throws IOException {
		// TODO 自动生成的方法存根
		Read in = new Read();
		int n = in.nextInt(),res=0;
		HashSet<Integer> scodeHashSet = new HashSet<>();
		int [] count = new int [7];
		for(int i=0;i<n;i++) {
			scodeHashSet.add(in.nextInt());
		}
		while(n>0) {
			res=0;
			for(int i=0;i<7;i++) {
				if(scodeHashSet.contains(in.nextInt())) {
					++res;
				}
			}
			++count[6-res];
			--n;
		}
		for(int i:count) {
			System.out.print(i+" ");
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
