package heapAndBitP1801;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.Collections;
import java.util.PriorityQueue;

public class Main {
	public static void main(String [] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int m = in.nextInt(), n = in.nextInt(), p = 0;
		int [] nums = new int[m+1];
		int [] query = new int [n];
		for(int i = 1 ;i <= m; ++i) {
			nums[i] = in.nextInt();
		}
		for(int i = 0; i < n; ++i) {
			query[i] = in.nextInt();
		}
		PriorityQueue<Integer> minHeap = new PriorityQueue<Integer>();
		PriorityQueue<Integer> maxHeap = new PriorityQueue<Integer>(Collections.reverseOrder());
		// 当前元素小于小根堆堆顶则移入大根堆，同时控制大根堆大小始终为get - 1，则小根堆对顶一定是第get大的元素
		for(int i = 0; i < n; ++i) {
			while(p < query[i]) {
				++p;
				maxHeap.offer(nums[p]);
				minHeap.offer(maxHeap.poll());
			}
			pw.println(minHeap.peek());
			maxHeap.offer(minHeap.poll());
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
