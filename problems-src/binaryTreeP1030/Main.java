package binaryTreeP1030;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {
	public static StringBuffer str = new StringBuffer();
	public static void main(String [] args)throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Scanner in = new Scanner(System.in);
		String orders = in.nextLine(),posts=in.nextLine();
		preOrderTraversal(orders,posts);
		pw.println(str.toString());
		in.close();
		pw.flush();
	}

	public static void preOrderTraversal(String inorders, String posts) {
        if (inorders.length() == 0 || posts.length() == 0) {
            return; // 
        }
		if(inorders.length()==1 || posts.length()==1) {
			str.append(inorders);
			return;
		}
        char root = posts.charAt(posts.length() - 1);
        str.append(root); 

        int rootIndex = inorders.indexOf(root);

        String leftInorder = inorders.substring(0, rootIndex);
        String rightInorder = inorders.substring(rootIndex + 1);

        String leftPost = posts.substring(0, leftInorder.length());
        String rightPost = posts.substring(leftInorder.length(), posts.length() - 1);
       
        preOrderTraversal(leftInorder, leftPost);
        preOrderTraversal(rightInorder, rightPost);
		
	}
}
