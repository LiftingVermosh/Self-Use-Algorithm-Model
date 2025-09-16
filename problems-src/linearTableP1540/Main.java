package linearTableP1540;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.ArrayList;
import java.util.Arrays;

public class Main {
	public static void main(String [] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int m=in.nextInt(),n=in.nextInt(),curUsedMemory=0,lookingupTime=0;
		boolean [] inMemory = new boolean [1001];
		ArrayList<Integer> curNumsInMemory = new ArrayList<Integer>();
		Arrays.fill(inMemory, false);
		while(n-->0) {
			int i=in.nextInt();
			if(inMemory[i]) {
				continue;
			}
			if(curUsedMemory==m) {
				inMemory[curNumsInMemory.get(0)]=false;
				curNumsInMemory.remove(0);
				curNumsInMemory.add(i);
			}else {
				curNumsInMemory.add(i);
				++curUsedMemory;
			}
			inMemory[i]=true;
			++lookingupTime;
		}
		pw.println(lookingupTime);
		in.close();
		pw.flush();
	}
	public static class Read{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StreamTokenizer tk = new StreamTokenizer(br);
		public int nextInt() throws IOException{
			tk.nextToken();
			return (int)tk.nval;
		}		
		public long nextLong() throws IOException{
			tk.nextToken();
			return (long)tk.nval;
		}
		public double nextDouble() throws IOException{
			tk.nextToken();
			return (double)tk.nval;
		}
		public void close() throws IOException{
			br.close();
		}
	}
}
