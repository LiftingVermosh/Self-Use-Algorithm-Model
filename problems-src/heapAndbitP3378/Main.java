package heapAndbitP3378;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;

public class Main {
	public static void main(String [] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int n =in.nextInt();
		Heap heap = new Heap(n);
		while(n-- > 0) {
			int op = in.nextInt();
			if(op == 1) {
				int num = in.nextInt();
				heap.insert(num);
			}else if (op == 2) {
				pw.println(heap.getMin());
			}else if(op == 3){
				heap.remove();
			}else {
				pw.println("Invaild input!");
			}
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
	public static class Heap {
		
	    private int[] heap;
	    private int size;
	    private int capacity;

	    public Heap(int capacity) {
	        this.capacity = capacity;
	        this.size = 0;
	        this.heap = new int[capacity + 1]; // 0索引不使用
	    }

	    // 插入元素
	    public void insert(int element) {
	        if (this.size == this.capacity) {
	            throw new IllegalStateException("Heap is full");
	        }
	        this.size++;
	        this.heap[size] = element;
	        heapifyUp(this.size);
	    }

	    // 删除堆顶元素
	    public int remove() {
	        if (this.size == 0) {
	            throw new IllegalStateException("Heap is empty");
	        }
	        int min = this.heap[1];
	        this.heap[1] = this.heap[this.size];
	        this.size--;
	        heapifyDown(1);
	        return min;
	    }

	    // 获取堆顶元素
	    public int getMin() {
	        if (this.size == 0) {
	            throw new IllegalStateException("Heap is empty");
	        }
	        return this.heap[1];
	    }

	    // 上浮操作
	    private void heapifyUp(int index) {
	        while (index > 1 && this.heap[index] < this.heap[index / 2]) {
	            swap(index, index / 2);
	            index = index / 2;
	        }
	    }

	    // 下沉操作
	    private void heapifyDown(int index) {
	        int left = 2 * index;
	        int right = 2 * index + 1;
	        int smallest = index;

	        if (left <= this.size && this.heap[left] < this.heap[smallest]) {
	            smallest = left;
	        }
	        if (right <= this.size && this.heap[right] < this.heap[smallest]) {
	            smallest = right;
	        }
	        if (smallest != index) {
	            swap(index, smallest);
	            heapifyDown(smallest);
	        }
	    }

	    // 交换两个元素
	    private void swap(int i, int j) {
	        int temp = this.heap[i];
	        this.heap[i] = this.heap[j];
	        this.heap[j] = temp;
	    }
	}
}
