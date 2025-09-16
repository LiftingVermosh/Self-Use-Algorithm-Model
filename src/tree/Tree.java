package tree;

/**
 * 多叉树实现类
 * 使用链表的方式实现
 */
public class Tree {
    
    /**
     * 树节点类
     */
    private static class TreeNode {
        int data;                    // 节点数据
        TreeNode firstChild;         // 第一个子节点
        TreeNode nextSibling;        // 下一个兄弟节点
        
        /**
         * 节点构造函数
         * @param data 节点数据
         */
        TreeNode(int data) {
            this.data = data;
            this.firstChild = null;
            this.nextSibling = null;
        }
    }
    
    private TreeNode root;           // 根节点
    
    /**
     * 树构造函数
     */
    public Tree() {
        this.root = null;
    }
    
    /**
     * 设置根节点
     * @param data 根节点数据
     */
    public void setRoot(int data) {
        this.root = new TreeNode(data);
    }
    
    /**
     * 添加子节点
     * @param parentData 父节点数据
     * @param childData 子节点数据
     * @return 如果添加成功返回true，否则返回false
     */
    public boolean addChild(int parentData, int childData) {
        TreeNode parent = findNode(root, parentData);
        if (parent == null) {
            return false;
        }
        
        TreeNode newNode = new TreeNode(childData);
        
        if (parent.firstChild == null) {
            parent.firstChild = newNode;
        } else {
            TreeNode current = parent.firstChild;
            while (current.nextSibling != null) {
                current = current.nextSibling;
            }
            current.nextSibling = newNode;
        }
        return true;
    }
    
    /**
     * 查找节点
     * @param node 当前节点
     * @param data 要查找的数据
     * @return 找到的节点，如果未找到返回null
     */
    private TreeNode findNode(TreeNode node, int data) {
        if (node == null) {
            return null;
        }
        if (node.data == data) {
            return node;
        }
        
        // 先查找子节点
        TreeNode found = findNode(node.firstChild, data);
        if (found != null) {
            return found;
        }
        
        // 再查找兄弟节点
        return findNode(node.nextSibling, data);
    }
    
    /**
     * 前序遍历
     */
    public void preOrderTraversal() {
        System.out.print("前序遍历: ");
        preOrder(root);
        System.out.println();
    }
    
    private void preOrder(TreeNode node) {
        if (node == null) return;
        System.out.print(node.data + " ");
        preOrder(node.firstChild);
        preOrder(node.nextSibling);
    }
    
    /**
     * 后序遍历
     */
    public void postOrderTraversal() {
        System.out.print("后序遍历: ");
        postOrder(root);
        System.out.println();
    }
    
    private void postOrder(TreeNode node) {
        if (node == null) return;
        postOrder(node.firstChild);
        System.out.print(node.data + " ");
        postOrder(node.nextSibling);
    }
    
    /**
     * 层序遍历
     */
    public void levelOrderTraversal() {
        if (root == null) return;
        
        java.util.Queue<TreeNode> queue = new java.util.LinkedList<>();
        queue.offer(root);
        
        System.out.print("层序遍历: ");
        while (!queue.isEmpty()) {
            TreeNode current = queue.poll();
            System.out.print(current.data + " ");
            
            // 将当前节点的所有子节点加入队列
            TreeNode child = current.firstChild;
            while (child != null) {
                queue.offer(child);
                child = child.nextSibling;
            }
        }
        System.out.println();
    }
    
    /**
     * 获取树的高度
     * @return 树的高度
     */
    public int getHeight() {
        return getHeight(root);
    }
    
    private int getHeight(TreeNode node) {
        if (node == null) return 0;
        
        int maxChildHeight = 0;
        TreeNode child = node.firstChild;
        while (child != null) {
            maxChildHeight = Math.max(maxChildHeight, getHeight(child));
            child = child.nextSibling;
        }
        
        return maxChildHeight + 1;
    }
    
    /**
     * 判断树是否为空
     * @return 如果树为空返回true，否则返回false
     */
    public boolean isEmpty() {
        return root == null;
    }
}

