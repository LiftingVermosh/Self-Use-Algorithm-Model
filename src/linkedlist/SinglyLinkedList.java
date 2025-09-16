package linkedlist;
/**
 * 单向链表实现类
 * 提供链表的基本操作：插入、删除、查找、遍历等
 */
public class SinglyLinkedList {
    
    /**
     * 链表节点类
     * 包含数据和指向下一个节点的指针
     */
    private static class Node {
        int data;        // 节点数据
        Node next;       // 指向下一个节点的指针
        
        /**
         * 节点构造函数
         * @param data 节点数据
         */
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    
    private Node head;    // 链表头节点
    private int size;     // 链表长度
    
    /**
     * 链表构造函数
     * 初始化空链表
     */
    public SinglyLinkedList() {
        this.head = null;
        this.size = 0;
    }
    
    /**
     * 在链表头部插入新节点
     * @param data 要插入的数据
     */
    public void insertAtHead(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
        size++;
    }
    
    /**
     * 在链表尾部插入新节点
     * @param data 要插入的数据
     */
    public void insertAtTail(int data) {
        Node newNode = new Node(data);
        
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }
    
    /**
     * 在指定位置插入新节点
     * @param index 插入位置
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
        Node current = head;
        
        // 移动到要插入位置的前一个节点
        for (int i = 0; i < index - 1; i++) {
            current = current.next;
        }
        
        newNode.next = current.next;
        current.next = newNode;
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
        head = head.next;
        size--;
        return deletedData;
    }
    
    /**
     * 删除尾节点
     * @return 被删除节点的数据，如果链表为空返回-1
     */
    public int deleteAtTail() {
        if (head == null) {
            return -1;
        }
        
        if (head.next == null) {
            return deleteAtHead();
        }
        
        Node current = head;
        while (current.next.next != null) {
            current = current.next;
        }
        
        int deletedData = current.next.data;
        current.next = null;
        size--;
        return deletedData;
    }
    
    /**
     * 删除指定位置的节点
     * @param index 要删除的位置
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
        
        Node current = head;
        for (int i = 0; i < index - 1; i++) {
            current = current.next;
        }
        
        int deletedData = current.next.data;
        current.next = current.next.next;
        size--;
        return deletedData;
    }
    
    /**
     * 查找指定数据在链表中的位置
     * @param data 要查找的数据
     * @return 数据所在的位置，如果未找到返回-1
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
     * @param index 位置索引
     * @return 节点数据
     * @throws IndexOutOfBoundsException 如果索引超出范围
     */
    public int get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("索引超出范围: " + index);
        }
        
        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        
        return current.data;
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
        size = 0;
    }
    
    /**
     * 打印链表所有元素
     */
    public void display() {
        Node current = head;
        System.out.print("链表内容: ");
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }
}
