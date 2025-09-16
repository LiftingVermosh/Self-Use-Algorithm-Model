package branchStructureP5712;

/* P5712 Apples
 * 小 B 喜欢吃苹果。她今天吃掉了 x 个苹果。
 * 英语课上学到了 apple 这个词语，想用它来造句。
 * 如果她吃了 1 个苹果，就输出 Today, I ate 1 apple.；
 * 如果她没有吃，那么就把 1 换成 0；
 * 如果她吃了不止一个苹果，别忘了 apple 这个单词后面要加上代表复数的 s。
 * 你能帮她完成这个句子吗？
 */

import java.io.*;
import java.util.*;

public class Main {
	public static void main(String args[]) throws IOException {
		Read in = new Read();
		int m =in.nextInt();
		if(m==1 || m==0) {
			System.out.println("Today, I ate "+m+" apple.");
		}else {
			System.out.println("Today, I ate "+m+" apples.");
		}
	}
    public static class Read{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer tk = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
        public int nextInt()throws IOException {
            tk.nextToken();
            return (int)tk.nval;
        }
        public long nextLong()throws IOException {
            tk.nextToken();
            return (long)tk.nval;
        }
        public float nextFloat()throws IOException {
            tk.nextToken();
            return (float)tk.nval;
        }
        public void close()throws IOException {
            br.close();
        }
    }
}

