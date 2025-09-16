package model_Heap;

public class Model_Heap {
    private static int[] heap;
    private static int size;
    private static int capacity;

    public Model_Heap(int capacity) {
        this.capacity = capacity;
        this.size = 0;
        this.heap = new int[capacity + 1]; // 0索引不使用
    }

    // 插入元素
    public static void insert(int element) {
        if (size == capacity) {
            throw new IllegalStateException("Heap is full");
        }
        size++;
        heap[size] = element;
        heapifyUp(size);
    }

    // 删除堆顶元素
    public static int remove() {
        if (size == 0) {
            throw new IllegalStateException("Heap is empty");
        }
        int min = heap[1];
        heap[1] = heap[size];
        size--;
        heapifyDown(1);
        return min;
    }

    // 获取堆顶元素
    public static int getMin() {
        if (size == 0) {
            throw new IllegalStateException("Heap is empty");
        }
        return heap[1];
    }

    // 上浮操作
    private static void heapifyUp(int index) {
        while (index > 1 && heap[index] < heap[index / 2]) {
            swap(index, index / 2);
            index = index / 2;
        }
    }

    // 下沉操作
    private static void heapifyDown(int index) {
        int left = 2 * index;
        int right = 2 * index + 1;
        int smallest = index;

        if (left <= size && heap[left] < heap[smallest]) {
            smallest = left;
        }
        if (right <= size && heap[right] < heap[smallest]) {
            smallest = right;
        }
        if (smallest != index) {
            swap(index, smallest);
            heapifyDown(smallest);
        }
    }

    // 交换两个元素
    private static void swap(int i, int j) {
        int temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }
}