package stackandqueue;

/**
 * 队列实现类
 * 本质为开数组存储数据，然后维持队列头队列尾两个指针
 * 先进先出(FIFO)数据结构
 */
public class Queue {
    private int[] array;     // 存储队列元素的数组
    private int front;       // 队头指针
    private int rear;        // 队尾指针
    private int size;        // 队列中元素数量
    private int capacity;    // 队列容量
    
    /**
     * 默认构造函数
     * 初始化容量为10的队列
     */
    public Queue() {
        this.capacity = 10;
        this.array = new int[capacity];
        this.front = 0;
        this.rear = -1;
        this.size = 0;
    }
    
    /**
     * 指定容量的构造函数
     * @param capacity 队列的初始容量
     */
    public Queue(int capacity) {
        this.capacity = capacity;
        this.array = new int[capacity];
        this.front = 0;
        this.rear = -1;
        this.size = 0;
    }
    
    /**
     * 入队操作
     * @param data 要加入队列的数据
     * @throws IllegalStateException 如果队列已满
     */
    public void enqueue(int data) {
        if (isFull()) {
            throw new IllegalStateException("队列已满，无法入队");
        }
        rear = (rear + 1) % capacity;
        array[rear] = data;
        size++;
    }
    
    /**
     * 出队操作
     * @return 队头元素
     * @throws IllegalStateException 如果队列为空
     */
    public int dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("队列为空，无法出队");
        }
        int data = array[front];
        front = (front + 1) % capacity;
        size--;
        return data;
    }
    
    /**
     * 查看队头元素（不出队）
     * @return 队头元素
     * @throws IllegalStateException 如果队列为空
     */
    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("队列为空，无法查看队头元素");
        }
        return array[front];
    }
    
    /**
     * 判断队列是否为空
     * @return 如果队列为空返回true，否则返回false
     */
    public boolean isEmpty() {
        return size == 0;
    }
    
    /**
     * 判断队列是否已满
     * @return 如果队列已满返回true，否则返回false
     */
    public boolean isFull() {
        return size == capacity;
    }
    
    /**
     * 获取队列中元素数量
     * @return 队列中元素数量
     */
    public int size() {
        return size;
    }
    
    /**
     * 清空队列
     */
    public void clear() {
        front = 0;
        rear = -1;
        size = 0;
    }
    
    /**
     * 获取队列容量
     * @return 队列的容量
     */
    public int getCapacity() {
        return capacity;
    }
}

