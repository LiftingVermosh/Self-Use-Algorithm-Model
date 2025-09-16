package P1554;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StreamTokenizer;

public class Main {
	public static void main(String args[]) throws IOException{
		Read in = new Read();
		int [] res = new int [10];
		int M=in.nextInt();
		int N=in.nextInt();
		StringBuffer str = new StringBuffer();
		for(int i=M;i<=N;i++) {
			str.append(i);
		}
		char [] c = str.toString().toCharArray();
		for(char x:c) {
			++res[(int)(x-'0')];
		}
		for(int i:res) {
			System.out.print(i+" ");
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
