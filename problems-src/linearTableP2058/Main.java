package linearTableP2058;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.ArrayDeque;
import java.util.Queue;

public class Main {
	public static final int sub = 86400;
	public static void main(String [] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int n=in.nextInt(),curShift=0,beforeShift=0,curCategory=0;
		long [] shipsReachTime = new long [n];
		int [] res = new int [n], passangerSize =  new int [n];
		int [] countrys = new int [(int)1e5+1];
		Queue<Integer> passangers = new ArrayDeque<Integer>();
		for(curShift=0;curShift<n;++curShift) {
			
			//读入船只到达时间、船上乘客数量
			shipsReachTime[curShift]=in.nextInt();
			passangerSize[curShift]=in.nextInt();
			
			//判断这艘船到达之后是否有前置船超时
			if(shipsReachTime[curShift]-shipsReachTime[beforeShift]>=sub) {
				
				//有的话调用该船乘客数量并在队列中弹出
				for(int i=0;i<passangerSize[beforeShift];++i) {
					int passanger = passangers.poll();
					
					//维护各国籍剩余乘客数量并判断是否减少了种类
					--countrys[passanger];
					if(countrys[passanger]==0) {
						--curCategory;
					}
				}
				
				//前置船指针+1
				++beforeShift;
			}
			
			//将该船乘客分类加入队列、乘客国籍
			for(int i=0;i<passangerSize[curShift];++i) {
				int passanger = in.nextInt();
				passangers.add(passanger);
				++countrys[passanger];
				
				//特判有无新国籍乘客
				if(countrys[passanger]==1) {
					++curCategory;
				}
			}
			
			//更新结果
			res[curShift]=curCategory;
		}
		
		for(int i:res) {
			pw.println(i);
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
