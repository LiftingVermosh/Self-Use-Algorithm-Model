package binaryTreeP4913;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.LinkedList;
import java.util.Queue;

public class Main {
    public static void main(String[] args) throws IOException {
        PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
        Read in = new Read();
        int n = in.nextInt();
        BinaryTree[] binaryTrees = new BinaryTree[n + 1];
        Queue<BinaryTree> queue = new LinkedList<>();
        for(int i=1;i<=n;++i) {
        	binaryTrees[i]= new BinaryTree(i);
        }
        
        // 初始化根节点
        binaryTrees[0]=new BinaryTree(-1, null, null);
        binaryTrees[1].parent=null;
        queue.add(binaryTrees[1]);

        // 构建二叉树
        for (int i = 1; i <= n; ++i) {
            int l = in.nextInt();
            int r = in.nextInt();
            binaryTrees[i].leftChild=binaryTrees[l];
            binaryTrees[i].rightChild=binaryTrees[r];
            if (l > 0) {
                binaryTrees[l].parent=binaryTrees[i];
            }
            if (r > 0) {
                binaryTrees[r].parent=binaryTrees[i];
            }
        }

        // 层次遍历计算深度
        int depth = 0;
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            for (int i = 0; i < levelSize; ++i) {
                BinaryTree p = queue.poll();
                if (p.leftChild != null) {
                    queue.add(p.leftChild);
                }
                if (p.rightChild != null) {
                    queue.add(p.rightChild);
                }
            }
            ++depth;
        }
        pw.println(depth-1);
        in.close();
        pw.flush();
    }

    public static class BinaryTree {
        int value;
        BinaryTree leftChild, rightChild, parent;

        public BinaryTree() {
            this.leftChild = null;
            this.rightChild = null;
            this.parent = null;
        }        
        
        public BinaryTree(int v) {
            this.value=v;
        }

        public BinaryTree(int v, BinaryTree l, BinaryTree r) {
            this.value = v;
            this.leftChild = l;
            this.rightChild = r;
            this.parent = null;
        }
    }

    public static class Read {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer tk = new StreamTokenizer(br);

        public int nextInt() throws IOException {
            tk.nextToken();
            return (int) tk.nval;
        }

        public void close() throws IOException {
            br.close();
        }
    }
}