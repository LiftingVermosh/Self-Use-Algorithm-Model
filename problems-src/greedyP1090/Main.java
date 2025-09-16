package greedyP1090;
/*
 * sort+双栈TLE
 * 考虑小根堆（双栈其实参考了这个，主要是卡sort了）
 * Java中小根堆可用PriorityQueue类实现
 * 当然也可以手写（
 */
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		PriorityQueue<Long> fruit = new PriorityQueue<Long>();
		int n = in.nextInt();
		long res =0L,ans=0L;
		while(n-->0) {
			fruit.add(in.nextLong());
		}
		ans+=fruit.poll();
		while(!fruit.isEmpty()) {
			ans+=fruit.poll();
			res+=ans;
			if(!fruit.isEmpty() && ans>fruit.peek()) {
				fruit.add(ans);
				ans=fruit.poll();
			}
		}
		pw.println(res);
		in.close();
		pw.flush();
	}
	public static class Read{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StreamTokenizer tk = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
		public int nextInt() throws IOException{
			tk.nextToken();
			return (int)tk.nval;
		}
		public long nextLong() throws IOException{
			tk.nextToken();
			return (long)tk.nval;
		}
	    public double nextDouble() throws IOException {
	        tk.nextToken();
	        return (double) tk.nval;
	    }
	    public void close() throws IOException {
	    	br.close();
	    }
	}
	
	//丧心病狂的手写部分
	public static class MinHeap {
		private List<Integer> heap;

	    public MinHeap() {
	        heap = new ArrayList<>();
	    }

	    // 插入元素
	    public void insert(int value) {
	        heap.add(value);
	        heapifyUp(heap.size() - 1);
	    }

	    // 删除堆顶元素
	    public int deleteMin() {
	        if (heap.isEmpty()) {
	            throw new IllegalStateException("Heap is empty");
	        }
	        int min = heap.get(0);
	        int lastElement = heap.remove(heap.size() - 1); 
	        if (!heap.isEmpty()) {
	            heap.set(0, lastElement); // 将最后一个元素移到堆顶
	            heapifyDown(0);
	        }
	        return min;
	    }

	    // 获取堆顶元素
	    public int getMin() {
	        if (heap.isEmpty()) {
	            throw new IllegalStateException("Heap is empty");
	        }
	        return heap.get(0);
	    }

	    // 检查堆是否为空
	    public boolean isEmpty() {
	        return heap.isEmpty();
	    }

	    // 向上调整
	    private void heapifyUp(int index) {
	        while (index > 0) {
	            int parentIndex = (index - 1) / 2; // 计算父节点的索引
	            if (heap.get(index) < heap.get(parentIndex)) {
	                swap(index, parentIndex);
	                index = parentIndex;
	            } else {
	                break; // 如果当前节点大于父节点，停止调整
	            }
	        }
	    }

	    // 向下调整
	    private void heapifyDown(int index) {
	        int size = heap.size();
	        while (true) {
	            int leftChildIndex = 2 * index + 1;
	            int rightChildIndex = 2 * index + 2;
	            int smallestIndex = index;

	            if (leftChildIndex < size && heap.get(leftChildIndex) < heap.get(smallestIndex)) {
	                smallestIndex = leftChildIndex;
	            }
	            if (rightChildIndex < size && heap.get(rightChildIndex) < heap.get(smallestIndex)) {
	                smallestIndex = rightChildIndex;
	            }

	            if (smallestIndex != index) {
	                swap(index, smallestIndex);
	                index = smallestIndex;
	            } else {
	                break;
	            }
	        }
	    }

	    // 交换两个节点的值
	    private void swap(int i, int j) {
	        int temp = heap.get(i);
	        heap.set(i, heap.get(j));
	        heap.set(j, temp);
	    }

	    // 打印堆的内容
	    public void printHeap() {
	        System.out.println(heap);
	    }
	}
}

/* sort双栈TLE代码
	int n =in.nextInt();
	long res=0L,ans=0L;
	long [] fruit = new long [n];
	Stack<Long> weight = new Stack<Long>();
	Stack<Long> temp = new Stack<Long>();
	for(int i=0;i<n;++i) {
		fruit[i]=in.nextInt();
	}
	Arrays.sort(fruit);
	ans=fruit[0];
	for(int i=n-1;i>0;--i) {
		weight.add(fruit[i]);
	}
	while(!weight.isEmpty()) {
		ans+=weight.pop();
		res+=ans;
		//这块写的很抽象，回头看看改改
		if(!weight.isEmpty() && ans>weight.peek()) {
			while(!weight.isEmpty() && ans>weight.peek()) {
				temp.add(weight.pop());
			}
			weight.add(ans);
			while(temp.size()!=1) {
				weight.add(temp.pop());
			}
			ans=temp.pop();
		}
	}
	System.out.println(res);
*/
