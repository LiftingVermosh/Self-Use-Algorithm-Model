package bianryTreeP1827;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {
    public static StringBuffer postorderTraversalsstr = new StringBuffer();

    public static void main(String[] args) throws IOException {
        PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
        Scanner in = new Scanner(System.in);
        String inorderTraversal = in.nextLine();
        String preorderTraversal = in.nextLine();
        FindPostorderTraversal(preorderTraversal, inorderTraversal);
        pw.println(postorderTraversalsstr.toString());
        in.close();
        pw.flush();
    }

    public static void FindPostorderTraversal(String pre, String in) {
        if (pre.isEmpty() || in.isEmpty()) {
            return;
        }

        // 寻根
        char root=pre.charAt(0);
        int rootIndex=in.indexOf(root);

        // 切割
        String inLeft=in.substring(0, rootIndex);
        String inRight=in.substring(rootIndex + 1);
        String preLeft=pre.substring(1, 1 + inLeft.length());
        String preRight=pre.substring(1 + inLeft.length());

        // 递归处理
        FindPostorderTraversal(preLeft, inLeft);
        FindPostorderTraversal(preRight, inRight);

        // 将根节点添加到后序遍历结果中
        postorderTraversalsstr.append(root);
    }
}