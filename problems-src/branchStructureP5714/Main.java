package branchStructureP5714;

/*
 * BMI 指数是国际上常用的衡量人体胖瘦程度的一个标准，其算法是\frac{m}{h^2}
 * 其中 m 是指体重（千克），h 是指身高（米）。不同体型范围与判定结果如下：
 * 小于 18.5：体重过轻，输出 Underweight；
 * 大于等于 18.5 且小于 24：正常体重，输出 Normal；
 * 大于等于 24：肥胖，不仅要输出 BMI 值（使用 cout 的默认精度），然后换行，还要输出 Overweight；
 * 现在给出体重和身高数据，需要根据 BMI 指数判断体型状态并输出对应的判断。
 * 对于非 C++ 语言，在输出时，请四舍五入保留六位有效数字输出，如果小数部分存在后缀 0，不要输出后缀 0。
 * 请注意，保留六位有效数字不是保留六位小数。例如 123.4567 应该输出为 123.457，5432.10 应该输出为 5432.1。
 */

import java.io.*;

public class Main {
	public static void main(String args[]) throws IOException {
		Read in = new Read();
		double m =in.nextDouble();
		double h=in.nextDouble();
		double BMI=m/(h*h);
		if(BMI<18.5) {
			System.out.println("Underweight");
		}else if(BMI>18.5 && BMI<24){
			System.out.println("Normal");
		}else {
			System.out.println(String.format("%.6g", BMI));
			System.out.println("Overweight");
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
        public double nextDouble()throws IOException {
            tk.nextToken();
            return (double)tk.nval;
        }
        public void close()throws IOException {
            br.close();
        }
    }
}