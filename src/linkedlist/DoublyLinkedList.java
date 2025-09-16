package linkedlist;

/**
 * 双向链表实现类
 * 提供链表的基本操作：插入、删除、查找、遍历等
 * 每个节点包含指向前驱和后继节点的指针
 */
public class DoublyLinkedList {
    
    /**
     * 双向链表节点类
     * 包含数据、指向前驱节点的指针和指向后继节点的指针
     */
    private static class Node {
        int data;        // 节点数据
        Node prev;       // 指向前驱节点的指针
        Node next;       // 指向后继节点的指针
        
        /**
         * 节点构造函数
         * @param data 节点数据
         */
        Node(int data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }
    
    private Node head;    // 链表头节点
    private Node tail;    // 链表尾节点
    private int size;     // 链表长度
    
    /**
     * 链表构造函数
     * 初始化空链表
     */
    public DoublyLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }
    
    /**
     * 在链表头部插入新节点
     * @param data 要插入的数据
     */
    public void insertAtHead(int data) {
        Node newNode = new Node(data);
        
        if (head == null) {
            // 空链表情况
            head = newNode;
            tail = newNode;
        } else {
            // 非空链表情况
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        size++;
    }
    
    /**
     * 在链表尾部插入新节点
     * @param data 要插入的数据
     */
    public void insertAtTail(int data) {
        Node newNode = new Node(data);
        
        if (tail == null) {
            // 空链表情况
            head = newNode;
            tail = newNode;
        } else {
            // 非空链表情况
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
    }
    
    /**
     * 在指定位置插入新节点
     * @param index 插入位置（从0开始）
     * @param data 要插入的数据
     * @throws IndexOutOfBoundsException 如果索引超出范围
     */
    public void insertAtIndex(int index, int data) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("索引超出范围: " + index);
        }
        
        if (index == 0) {
            insertAtHead(data);
            return;
        }
        
        if (index == size) {
            insertAtTail(data);
            return;
        }
        
        Node newNode = new Node(data);
        
        // 找到要插入位置的前一个节点
        Node current = getNode(index - 1);
        Node nextNode = current.next;
        
        // 更新指针关系
        current.next = newNode;
        newNode.prev = current;
        newNode.next = nextNode;
        nextNode.prev = newNode;
        
        size++;
    }
    
    /**
     * 删除头节点
     * @return 被删除节点的数据，如果链表为空返回-1
     */
    public int deleteAtHead() {
        if (head == null) {
            return -1;
        }
        
        int deletedData = head.data;
        
        if (head == tail) {
            // 只有一个节点的情况
            head = null;
            tail = null;
        } else {
            // 多个节点的情况
            head = head.next;
            head.prev = null;
        }
        
        size--;
        return deletedData;
    }
    
    /**
     * 删除尾节点
     * @return 被删除节点的数据，如果链表为空返回-1
     */
    public int deleteAtTail() {
        if (tail == null) {
            return -1;
        }
        
        int deletedData = tail.data;
        
        if (head == tail) {
            // 只有一个节点的情况
            head = null;
            tail = null;
        } else {
            // 多个节点的情况
            tail = tail.prev;
            tail.next = null;
        }
        
        size--;
        return deletedData;
    }
    
    /**
     * 删除指定位置的节点
     * @param index 要删除的位置（从0开始）
     * @return 被删除节点的数据
     * @throws IndexOutOfBoundsException 如果索引超出范围
     */
    public int deleteAtIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("索引超出范围: " + index);
        }
        
        if (index == 0) {
            return deleteAtHead();
        }
        
        if (index == size - 1) {
            return deleteAtTail();
        }
        
        // 找到要删除的节点
        Node current = getNode(index);
        int deletedData = current.data;
        
        // 更新前后节点的指针
        current.prev.next = current.next;
        current.next.prev = current.prev;
        
        size--;
        return deletedData;
    }
    
    /**
     * 获取指定位置的节点
     * @param index 位置索引（从0开始）
     * @return 对应位置的节点
     * @throws IndexOutOfBoundsException 如果索引超出范围
     */
    private Node getNode(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("索引超出范围: " + index);
        }
        
        // 根据位置选择从头或从尾开始遍历
        if (index < size / 2) {
            // 从前向后遍历
            Node current = head;
            for (int i = 0; i < index; i++) {
                current = current.next;
            }
            return current;
        } else {
            // 从后向前遍历
            Node current = tail;
            for (int i = size - 1; i > index; i--) {
                current = current.prev;
            }
            return current;
        }
    }
    
    /**
     * 查找指定数据在链表中的位置
     * @param data 要查找的数据
     * @return 数据所在的位置（从0开始），如果未找到返回-1
     */
    public int find(int data) {
        Node current = head;
        int index = 0;
        
        while (current != null) {
            if (current.data == data) {
                return index;
            }
            current = current.next;
            index++;
        }
        
        return -1;
    }
    
    /**
     * 获取指定位置的节点数据
     * @param index 位置索引（从0开始）
     * @return 节点数据
     * @throws IndexOutOfBoundsException 如果索引超出范围
     */
    public int get(int index) {
        return getNode(index).data;
    }
    
    /**
     * 从头部开始遍历链表
     */
    public void displayForward() {
        Node current = head;
        System.out.print("正向遍历: ");
        while (current != null) {
            System.out.print(current.data + " <-> ");
            current = current.next;
        }
        System.out.println("null");
    }
    
    /**
     * 从尾部开始遍历链表
     */
    public void displayBackward() {
        Node current = tail;
        System.out.print("反向遍历: ");
        while (current != null) {
            System.out.print(current.data + " <-> ");
            current = current.prev;
        }
        System.out.println("null");
    }
    
    /**
     * 判断链表是否为空
     * @return 如果链表为空返回true，否则返回false
     */
    public boolean isEmpty() {
        return head == null;
    }
    
    /**
     * 获取链表长度
     * @return 链表节点数量
     */
    public int size() {
        return size;
    }
    
    /**
     * 清空链表
     */
    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }
}

