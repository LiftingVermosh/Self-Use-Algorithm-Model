package redBlackTree;

public class Main {
	 public static void main(String[] args) {
		 
	 }
}


//红黑树节点类
class Node {
	
	 int key;
	 Node left, right, parent;
	 boolean color; // true 表示红色，false 表示黑色
	
	 public Node(int key) {
		 
	     this.key = key;
	     this.left = null;
	     this.right = null;
	     this.parent = null;
	     this.color = true; // 新节点默认为红色
	 }
}

//红黑树类
class RedBlackTree {
	
	 private Node root;
	 private Node TNULL;
	
	 // 构造函数
	 public RedBlackTree() {
		 
	     TNULL = new Node(0);
	     TNULL.color = false;
	     TNULL.left = null;
	     TNULL.right = null;
	     root = TNULL;
	 }
	
	 // 插入方法
	 public void insert(int key) {
		 
	     Node node = new Node(key);
	     node.left = TNULL;
	     node.right = TNULL;
	     node.color = true;
	
	     Node y = null;
	     Node x = this.root;
	
	     while (x != TNULL) {
	         y = x;
	         if (node.key < x.key) {
	             x = x.left;
	         } else {
	             x = x.right;
	         }
	     }
	
	     node.parent = y;
	     if (y == null) {
	         root = node;
	     } else if (node.key < y.key) {
	         y.left = node;
	     } else {
	         y.right = node;
	     }
	
	     if (node.parent == null) {
	         node.color = false;
	         return;
	     }
	
	     if (node.parent.parent == null) {
	         return;
	     }
	
	     fixInsert(node);
 }

 // 修复插入操作后的红黑树
 private void fixInsert(Node node) {
	 
     Node uncle;
     
     while (node != null && node != root && node.parent.color == true) {
         if (node.parent == node.parent.parent.right) {
             uncle = node.parent.parent.left;

             if (uncle.color == true) {
                 uncle.color = false;
                 node.parent.color = false;
                 node.parent.parent.color = true;
                 node = node.parent.parent;
             } else {
                 if (node == node.parent.left) {
                     node = node.parent;
                     rightRotate(node);
                 }
                 node.parent.color = false;
                 node.parent.parent.color = true;
                 leftRotate(node.parent.parent);
             }
         } else {
             uncle = node.parent.parent.right;

             if (uncle.color == true) {
                 uncle.color = false;
                 node.parent.color = false;
                 node.parent.parent.color = true;
                 node = node.parent.parent;
             } else {
                 if (node == node.parent.right) {
                     node = node.parent;
                     leftRotate(node);
                 }
                 node.parent.color = false;
                 node.parent.parent.color = true;
                 rightRotate(node.parent.parent);
             }
         }
     }

     root.color = false;
 }

 // 右旋操作
 private void rightRotate(Node node) {
	 
     Node y = node.left;
     node.left = y.right;

     if (y.right != TNULL) {
         y.right.parent = node;
     }

     y.parent = node.parent;

     if (node.parent == null) {
         this.root = y;
     } else if (node == node.parent.right) {
         node.parent.right = y;
     } else {
         node.parent.left = y;
     }

     y.right = node;
     node.parent = y;
 }

 // 左旋操作
 private void leftRotate(Node node) {
	 
     Node y = node.right;
     node.right = y.left;

     if (y.left != TNULL) {
         y.left.parent = node;
     }

     y.parent = node.parent;

     if (node.parent == null) {
         this.root = y;
     } else if (node == node.parent.left) {
         node.parent.left = y;
     } else {
         node.parent.right = y;
     }

     y.left = node;
     node.parent = y;
 }

 // 中序遍历
	 public void inorder() {
		 
	     inorderHelper(this.root);
	 }

	 private void inorderHelper(Node node) {
		 
	     if (node != TNULL) {
	         inorderHelper(node.left);
	         System.out.print(node.key + " ");
	         inorderHelper(node.right);
	     }
	 }
}

