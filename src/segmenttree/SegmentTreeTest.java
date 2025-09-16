package segmenttree;

public class SegmentTreeTest {
    // 主函数用于测试
    public static void main(String[] args) {
        int[] nums = {1, 3, 5, 7, 9, 11};
        SegmentTree segTree = new SegmentTree(nums);
        
        System.out.println("初始数组范围求和 [0, 2]: " + segTree.query(0, 2)); // 输出 1+3+5=9
        segTree.update(1, 10); // 更新索引1的值为10
        System.out.println("更新后范围求和 [0, 2]: " + segTree.query(0, 2)); // 输出 1+10+5=16
    }
}

