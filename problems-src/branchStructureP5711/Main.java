package branchStructureP5711;

/* LuoGu P5711 闰年判断
 * 输入一个年份，判断这一年是否是闰年，如果是输出 1，否则输出 0。
 * 1582 年以来，闰年的定义：
 * 普通闰年：公历年份是 4 的倍数，且不是 100 的倍数的，为闰年（如 2004 年、2020 年等就是闰年）。
 * 世纪闰年：公历年份是整百数的，必须是 400 的倍数才是闰年（如 1900 年不是闰年，2000 年是闰年）。
 */

import java.io.*;
import java.util.*;

public class Main {
	public static void main(String args[]) throws IOException {
		Read in = new Read();
		int m =in.nextInt();
		if(m%100!=0) {
			if(m%4==0) {
				System.out.println(1);
			}else {
				System.out.println(0);
			}
		}else if(m%400==0) {
			System.out.println(1);
		}else {
			System.out.println(0);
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