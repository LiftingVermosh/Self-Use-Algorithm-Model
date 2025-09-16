package branchStructureP5713;

/*
 * P5713 洛谷团队系统
 * 在洛谷上使用团队系统非常方便的添加自己的题目。
 * 如果在自己的电脑上配置题目和测试数据，每题需要花费时间 5 分钟；
 * 而在洛谷团队中上传私有题目，每题只需要花费 3 分钟，
 * 但是上传题目之前还需要一次性花费 11 分钟创建与配置团队。
 * 现在要配置 n 道题目，如果本地配置花费的总时间短，请输出 Local，否则输出 Luogu。
 */

import java.io.*;

public class Main {
	public static void main(String args[]) throws IOException {
		Read in = new Read();
		int m =in.nextInt();
		int n=11/2;
		if(m>n) {
			System.out.println("Luogu");
		}else {
			System.out.println("Local");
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