package stackandqueue;

/**
 * 栈实现类
 * 本质为一个维护栈顶的指针top，指向栈顶元素，栈底元素在数组的最下端，栈顶元素在数组的最上端
 * 后进先出(LIFO)数据结构
 */
public class Stack {
    private int[] array;     // 存储栈元素的数组
    private int top;         // 栈顶指针
    private int capacity;    // 栈容量
    
    /**
     * 默认构造函数
     * 初始化容量为10的栈
     */
    public Stack() {
        this.capacity = 10;
        this.array = new int[capacity];
        this.top = -1;
    }
    
    /**
     * 指定容量的构造函数
     * @param capacity 栈的初始容量
     */
    public Stack(int capacity) {
        this.capacity = capacity;
        this.array = new int[capacity];
        this.top = -1;
    }
    
    /**
     * 压栈操作
     * @param data 要压入栈的数据
     * @throws IllegalStateException 如果栈已满
     */
    public void push(int data) {
        if (isFull()) {
            throw new IllegalStateException("栈已满，无法压入元素");
        }
        array[++top] = data;
    }
    
    /**
     * 弹栈操作
     * @return 栈顶元素
     * @throws IllegalStateException 如果栈为空
     */
    public int pop() {
        if (isEmpty()) {
            throw new IllegalStateException("栈为空，无法弹出元素");
        }
        return array[top--];
    }
    
    /**
     * 查看栈顶元素（不弹出）
     * @return 栈顶元素
     * @throws IllegalStateException 如果栈为空
     */
    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("栈为空，无法查看栈顶元素");
        }
        return array[top];
    }
    
    /**
     * 判断栈是否为空
     * @return 如果栈为空返回true，否则返回false
     */
    public boolean isEmpty() {
        return top == -1;
    }
    
    /**
     * 判断栈是否已满
     * @return 如果栈已满返回true，否则返回false
     */
    public boolean isFull() {
        return top == capacity - 1;
    }
    
    /**
     * 获取栈中元素数量
     * @return 栈中元素数量
     */
    public int size() {
        return top + 1;
    }
    
    /**
     * 清空栈
     */
    public void clear() {
        top = -1;
    }
    
    /**
     * 获取栈容量
     * @return 栈的容量
     */
    public int getCapacity() {
        return capacity;
    }
}
