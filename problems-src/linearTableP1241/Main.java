package linearTableP1241;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.Scanner;
import java.util.Stack;

public class Main {
	public static void main(String [] args)throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Scanner in = new Scanner(System.in);
		Stack<Character> stack = new Stack<Character>();
		Stack<Character> homeless = new Stack<Character>();
		StringBuffer str = new StringBuffer();
		String string = in.nextLine();
		int l=string.length();
		for(int i=0;i<l;++i) {
			char c = string.charAt(i);
			if(c=='(' || c=='[' || c=='{') {
				stack.push(c);
			}else if(!stack.isEmpty()) {
				if(c==')') {
					if(stack.peek()=='(') {	
						stack.pop();
					}
					str.append("()");
				}else if(c==']') {
					if(stack.peek()=='[') {	
						stack.pop();
					}
					str.append("[]");
				}else if(c=='}') {
					if(stack.peek()=='{') {	
						stack.pop();
					}
					str.append("{}");
				}
			}else {
				homeless.push(c);
			}
		}
		while(!stack.isEmpty()) {
			if(stack.peek()=='(') {
				str.append("()");
			}else if(stack.peek()=='[') {
				str.append("[]");
			}else {
				str.append("{}");
			}
			stack.pop();
		}
		while(!homeless.isEmpty()) {
			if(homeless.peek()=='(') {
				str.append("()");
			}else if(homeless.peek()=='[') {
				str.append("[]");
			}else {
				str.append("{}");
			}
			homeless.pop();
		}
		pw.println(str.toString());
		in.close();
		pw.flush();
	}
}
