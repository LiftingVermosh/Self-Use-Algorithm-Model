package linearTableP1449;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Main {
	public static void main(String [] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		String s = in.br.readLine();
		char [] c = s.toCharArray();
		Stack<Integer> nums = new Stack<Integer>();
		Queue<Character> operator = new LinkedList<Character>();
		for(int i=0,p=-1;i<c.length;++i) {				
			while(!operator.isEmpty()) {
			char x = operator.poll();
			switch(x) {
				case '+':
					nums.add(nums.pop()+nums.pop());
					break;
				case '-':
					int a=nums.pop(),b=nums.pop();
					nums.add(b-a);
					break;
				case '*':
					nums.add(nums.pop()*nums.pop());
					break;
				case '/':
					int e=nums.pop(),d=nums.pop();
					nums.add(d/e);
					break;
			}
		}
			if(c[i]>='0' && c[i]<='9') {
				continue;
			}else if(c[i]=='.') {
				StringBuffer str= new StringBuffer();
				for(int j=p+1;j<i;++j) {
					str.append(c[j]);
					p=i;
				}
				nums.add(Integer.parseInt(str.toString()));
			}else if(c[i]=='@'){
				continue;
			}else {
				operator.add(c[i]);
				p=i;
			}
		}
		pw.println(nums.pop());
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
