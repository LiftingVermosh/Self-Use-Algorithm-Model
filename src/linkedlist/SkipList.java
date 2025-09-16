package linkedlist;

import java.util.Random;

/**
 * 跳表实现类
 * 这个来源于 LeetCode 1206：https://leetcode.cn/problems/design-skiplist/description/
 * 提供高效的查找、插入、删除操作，时间复杂度为O(log n)
 */
public class SkipList {
    
    /**
     * 跳表节点类
     * 包含数据和多层指针数组
     */
    private static class SkipListNode {
        int data;                    // 节点数据
        SkipListNode[] forward;      // 多层指针数组
        
        /**
         * 节点构造函数
         * @param data 节点数据
         * @param level 节点层数
         */
        SkipListNode(int data, int level) {
            this.data = data;
            this.forward = new SkipListNode[level + 1]; // 层数从0到level
        }
    }
    
    private static final int MAX_LEVEL = 16;     // 最大层数
    private static final double P = 0.5;         // 层数增长概率
    
    private SkipListNode head;       // 头节点（哨兵节点）
    private int level;               // 当前跳表的最大层数
    private int size;                // 跳表元素数量
    private Random random;           // 随机数生成器
    
    /**
     * 跳表构造函数
     * 初始化空跳表
     */
    public SkipList() {
        this.head = new SkipListNode(Integer.MIN_VALUE, MAX_LEVEL);
        this.level = 0;
        this.size = 0;
        this.random = new Random();
        
        // 初始化头节点的所有指针
        for (int i = 0; i <= MAX_LEVEL; i++) {
            head.forward[i] = null;
        }
    }
    
    /**
     * 随机生成节点层数
     * @return 随机层数（1到MAX_LEVEL之间）
     */
    private int randomLevel() {
        int lvl = 1;
        while (random.nextDouble() < P && lvl < MAX_LEVEL) {
            lvl++;
        }
        return lvl;
    }
    
    /**
     * 查找指定数据
     * @param data 要查找的数据
     * @return 如果找到返回true，否则返回false
     */
    public boolean search(int data) {
        SkipListNode current = head;
        
        // 从最高层开始查找
        for (int i = level; i >= 0; i--) {
            while (current.forward[i] != null && current.forward[i].data < data) {
                current = current.forward[i];
            }
        }
        
        // 移动到下一个节点（可能包含目标数据）
        current = current.forward[0];
        return current != null && current.data == data;
    }
    
    /**
     * 插入新数据
     * @param data 要插入的数据
     */
    public void insert(int data) {
        // 更新数组，记录每层需要更新的节点
        SkipListNode[] update = new SkipListNode[MAX_LEVEL + 1];
        SkipListNode current = head;
        
        // 从最高层开始查找插入位置
        for (int i = level; i >= 0; i--) {
            while (current.forward[i] != null && current.forward[i].data < data) {
                current = current.forward[i];
            }
            update[i] = current;
        }
        
        // 移动到下一个节点，检查是否已存在
        current = current.forward[0];
        if (current != null && current.data == data) {
            // 数据已存在，不重复插入
            return;
        }
        
        // 生成新节点的随机层数
        int newLevel = randomLevel();
        
        // 如果新节点的层数大于当前最大层数，更新update数组和level
        if (newLevel > level) {
            for (int i = level + 1; i <= newLevel; i++) {
                update[i] = head;
            }
            level = newLevel;
        }
        
        // 创建新节点
        SkipListNode newNode = new SkipListNode(data, newLevel);
        
        // 更新各层的指针
        for (int i = 0; i <= newLevel; i++) {
            newNode.forward[i] = update[i].forward[i];
            update[i].forward[i] = newNode;
        }
        
        size++;
    }
    
    /**
     * 删除指定数据
     * @param data 要删除的数据
     * @return 如果成功删除返回true，如果数据不存在返回false
     */
    public boolean delete(int data) {
        SkipListNode[] update = new SkipListNode[MAX_LEVEL + 1];
        SkipListNode current = head;
        
        // 从最高层开始查找要删除的节点
        for (int i = level; i >= 0; i--) {
            while (current.forward[i] != null && current.forward[i].data < data) {
                current = current.forward[i];
            }
            update[i] = current;
        }
        
        // 移动到要删除的节点
        current = current.forward[0];
        
        // 检查节点是否存在且数据匹配
        if (current == null || current.data != data) {
            return false;
        }
        
        // 更新各层的指针
        for (int i = 0; i <= level; i++) {
            if (update[i].forward[i] != current) {
                break;
            }
            update[i].forward[i] = current.forward[i];
        }
        
        // 如果删除的是最高层的节点，需要更新跳表层数
        while (level > 0 && head.forward[level] == null) {
            level--;
        }
        
        size--;
        return true;
    }
    
    /**
     * 获取跳表元素数量
     * @return 元素数量
     */
    public int size() {
        return size;
    }
    
    /**
     * 判断跳表是否为空
     * @return 如果为空返回true，否则返回false
     */
    public boolean isEmpty() {
        return size == 0;
    }
    
    /**
     * 清空跳表
     */
    public void clear() {
        for (int i = 0; i <= MAX_LEVEL; i++) {
            head.forward[i] = null;
        }
        level = 0;
        size = 0;
    }
    
    /**
     * 打印跳表结构（用于调试）
     */
    public void display() {
        System.out.println("跳表结构 (层数: " + level + ", 大小: " + size + "):");
        
        for (int i = level; i >= 0; i--) {
            SkipListNode current = head.forward[i];
            System.out.print("Level " + i + ": head -> ");
            
            while (current != null) {
                System.out.print(current.data + " -> ");
                current = current.forward[i];
            }
            System.out.println("null");
        }
        System.out.println();
    }
}
