package setP5250;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.LinkedList;
import java.util.TreeSet;

public class Main {
	public static void main(String [] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int n = in.nextInt();
		TreeSet<Integer> warehouse = new TreeSet<Integer>();
		LinkedList<String> res = new LinkedList<String>();
		while(n-->0) {
			int type = in.nextInt(),length=in.nextInt();
			if(type==1) {
				if(warehouse.contains(length)) {
					res.add("Already Exist");
				}else {
					warehouse.add(length);
				}
			}else {
				if(warehouse.isEmpty()) {
					res.add("Empty");
					continue;
				}
				if(warehouse.contains(length)) {
					res.add(Integer.toString(length));
					warehouse.remove(length);
					continue;
				}
				int min=warehouse.floor(length)==null?-1:warehouse.floor(length);
				int max=warehouse.ceiling(length)==null?-1:warehouse.ceiling(length);
				if(min==-1) {
					res.add(Integer.toString(max));
					warehouse.remove(max);
				}else if(max==-1){
					res.add(Integer.toString(min));
					warehouse.remove(min);
				}else {
					int nowRemove =max-length==length-min?min:Math.min(max-length, length-min);
					res.add(Integer.toString(nowRemove));
					warehouse.remove(nowRemove);
				}
			}
		}
		for(String s:res) {
			pw.println(s);
		}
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
