package segmentTreeP3870;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;

public class Main {
	public static void main(String args[]) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		
		in.close();
		pw.flush();
	}
	
	public static class SegmentTree{
		private int [] nums;
		private long [] trees,lazy;
		
		public SegmentTree(int [] nums) {
			this.nums = nums;
			trees = new long [nums.length * 4];
			lazy = new long [nums.length * 4];
		}
		
		public void build(int treeIndex, int left, int right) {
			if(left == right) {
				trees[treeIndex] = nums[left];
				return;
			}
			int mid = left + (right - left)/ 2;
			build(treeIndex * 2 + 1, left, mid);
			build(treeIndex * 2 + 2, mid + 1, right);
			trees[treeIndex] = trees[treeIndex * 2 + 1] + trees[treeIndex * 2 + 2];
			return;
		}
		
		public long query(int broadLeft, int broadRight) {
			return query(0, 0, nums.length - 1, broadLeft, broadRight);
		}
		
		private long query(int treeIndex,int left, int right,int broadLeft,int broadRight) {
			if(lazy[treeIndex] != 0) {
				trees[treeIndex] += (right - left + 1) * lazy[treeIndex];
				if(left != right) {
					trees[treeIndex * 2 + 1] += lazy[treeIndex];
					trees[treeIndex * 2 + 2] += lazy[treeIndex];
				}
				lazy[treeIndex] = 0;
			}
			
			if(broadLeft > right || broadRight < left) {
				return 0;
			}
			
			if(broadLeft <= left && broadRight >= right) {
				return trees[treeIndex];
			}
			
			int mid = left + (right - left) / 2;
			long leftSum = query(treeIndex * 2 + 1, left, mid, broadLeft, broadRight);
			long rightSum = query(treeIndex * 2 + 2, mid + 1, right, broadLeft, broadRight);
			return leftSum ^ rightSum;
		}
		
		public void update(int broadLeft, int broadRight, int val) {
			update(0, 0, nums.length - 1, broadLeft, broadRight, val);
		}
		
		private void update(int treeIndex, int left, int right, int broadLeft, int broadRight, int val){
			if(lazy[treeIndex] != 0) {
				trees[treeIndex] += (right - left + 1) * lazy[treeIndex];
				int mid = left + (right - left) / 2;
				if(left != right) {
					lazy[treeIndex * 2 + 1] ^= lazy[treeIndex];
					lazy[treeIndex * 2 + 2] ^= lazy[treeIndex];
				}
				if((mid - left + 1) % 2 == 1) {
					trees[treeIndex * 2 + 1] ^= lazy[treeIndex];
				}
				if((right - mid) % 2 == 1) {
					trees[treeIndex * 2 + 2] ^= lazy[treeIndex];
				}
				lazy[treeIndex] = 0;
			}
			
			if(broadLeft > right || broadRight < left) {
				return;
			}
			
			if(broadLeft <= left && broadRight >= right) {
				trees[treeIndex] ^= val;
				if(left != right) {
					trees[treeIndex * 2 + 1] ^= trees[treeIndex];
					trees[treeIndex * 2 + 2] ^= trees[treeIndex];
				}
				lazy[treeIndex] = 0;
				return;
			}
			
			int mid = left + (right - left) / 2;
			update(treeIndex * 2 + 1, left, mid, broadLeft, broadRight, val);
			update(treeIndex * 2 + 2, mid + 1, right, broadLeft, broadRight, val);	
			trees[treeIndex] = trees[treeIndex * 2 + 1] ^ trees[treeIndex * 2 + 2];
		}
	}
	
	public static class Read{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StreamTokenizer  tk = new StreamTokenizer(br);
		
		public int nextInt() throws IOException {
			tk.nextToken();
			return (int)tk.nval;
		}
		public long nextLong() throws IOException {
			tk.nextToken();
			return (long)tk.nval;
		}
		public double nextDouble() throws IOException {
			tk.nextToken();
			return tk.nval;
		}
		public void close() throws IOException{
			br.close();
		}
	}
}
