package linkedlist;

/*  
* 模型来源：Luogu 线性表题单
* https://www.luogu.com.cn/training/113#problems
* 测试由 ai 生成
*/

public class Test {
    public static void main(String[] args) {
        // 单链表
        SinglyLinkedList singlylist = new SinglyLinkedList();
        
        // 插入
        singlylist.insertAtHead(10);
        singlylist.insertAtTail(20);
        singlylist.insertAtIndex(1, 15);
        singlylist.display();
        
        // 查找
        System.out.println("查找15的位置: " + singlylist.find(15));
        System.out.println("查找25的位置: " + singlylist.find(25)); 
        
        // 删除
        System.out.println("删除头节点: " + singlylist.deleteAtHead());
        System.out.println("删除位置1的节点: " + singlylist.deleteAtIndex(1));
        singlylist.display(); 
        
        // 清空
        singlylist.clear();
        System.out.println("链表是否为空: " + singlylist.isEmpty()); 
            
        // 双链表
        DoublyLinkedList doublelist = new DoublyLinkedList();
        
        // 测试插入操作
        doublelist.insertAtHead(10);
        doublelist.insertAtTail(30);
        doublelist.insertAtIndex(1, 20);
        doublelist.displayForward(); // 输出: 10 <-> 20 <-> 30 <-> null
        doublelist.displayBackward(); // 输出: 30 <-> 20 <-> 10 <-> null
        
        // 测试查找操作
        System.out.println("查找20的位置: " + doublelist.find(20)); // 输出: 1
        System.out.println("获取位置1的数据: " + doublelist.get(1)); // 输出: 20
        
        // 测试删除操作
        System.out.println("删除头节点: " + doublelist.deleteAtHead()); // 输出: 10
        System.out.println("删除位置1的节点: " + doublelist.deleteAtIndex(1)); // 输出: 30
        doublelist.displayForward(); // 输出: 20 <-> null
        
        // 测试清空操作
        doublelist.clear();
        System.out.println("链表是否为空: " + doublelist.isEmpty()); // 输出: true

        // 跳表
        SkipList skiplist = new SkipList();
    
        // 插入
        System.out.println("插入测试:");
        int[] testData = {3, 6, 7, 9, 12, 19, 17, 26, 21, 25};
        for (int data : testData) {
            skiplist.insert(data);
            System.out.println("插入: " + data);
        }
        skiplist.display();
        
        // 查找
        System.out.println("查找测试:");
        System.out.println("查找7: " + skiplist.search(7));    // 输出: true
        System.out.println("查找15: " + skiplist.search(15));  // 输出: false
        System.out.println("查找25: " + skiplist.search(25));  // 输出: true
        
        // 删除
        System.out.println("\n删除测试:");
        System.out.println("删除7: " + skiplist.delete(7));    // 输出: true
        System.out.println("删除15: " + skiplist.delete(15));  // 输出: false
        System.out.println("删除25: " + skiplist.delete(25));  // 输出: true
        
        skiplist.display();
        
        // 空表和边界
        System.out.println("空表测试:");
        skiplist.clear();
        System.out.println("跳表是否为空: " + skiplist.isEmpty());  // 输出: true
        System.out.println("查找3: " + skiplist.search(3));        // 输出: false
        System.out.println("删除3: " + skiplist.delete(3));        // 输出: false
    }
}
