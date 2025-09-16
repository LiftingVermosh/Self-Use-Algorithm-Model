package basicMathProblemP2926;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;

public class Main {
    public static int[] counts = new int[(int) 1e6 + 1];
    public static int[] res = new int[(int) 1e6 + 1];
    public static boolean[] hasAppear = new boolean[(int) 1e6 + 1];

    public static void main(String[] args) throws IOException {
        PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
        Read in = new Read();
        int n = in.nextInt();
        int[] nums = new int[n];
        int maxNum = 0;

        // 读取输入并统计每个数字的出现次数
        for (int i = 0; i < n; ++i) {
            nums[i] = in.nextInt();
            ++counts[nums[i]];
            hasAppear[nums[i]]=true;
            maxNum = Math.max(maxNum, nums[i]);
        }

        // 预处理每个数字的因数
        for (int i = 1; i <= maxNum/2; ++i) {
        	if(!hasAppear[i]) {
        		continue;
        	}
        	System.out.println("curFactor:"+i);
        	for (int j = i; j <= maxNum; j += i) {
                if (hasAppear[j]) {        	
                	if(i==j) {
                        res[j]+=counts[i]-1;
                        continue;
                	}
                    res[j]+=counts[i];
                }
            }
        }

        // 输出结果
        for (int num : nums) {
            pw.println(res[num]);
        }

        in.close();
        pw.flush();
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