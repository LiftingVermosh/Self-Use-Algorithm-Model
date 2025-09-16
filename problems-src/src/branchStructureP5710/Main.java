package branchStructureP5710;

/*P5710 数的性质
 * 一些整数可能拥有以下的性质：
 * 性质 1：是偶数；
 * 性质 2：大于 4 且不大于 12。
 * 小 A 喜欢这两个性质同时成立的整数；
 * Uim 喜欢这至少符合其中一种性质的整数；
 * 小 B 喜欢刚好有符合其中一个性质的整数；
 * 正妹喜欢不符合这两个性质的整数。现在给出一个整数 
 * x，请问他们是否喜欢这个整数？
 */

import java.io.*;
import java.util.*;

public class Main {
	public static void main(String args[]) throws IOException {
		Read in = new Read();
		int m =in.nextInt();
		int a=0;
		StringBuffer s= new StringBuffer();
		if(m%2==0) {
			a++;
		}
		if(m>4 && m<=12) {
			a++;
		}
		if(a==2) {
			s.append("1 1 0 0");
		}else if(a==1){
			s.append("0 1 1 0");
		}else if(a==0){
			s.append("0 0 0 1");
		}
		System.out.println(s.toString());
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