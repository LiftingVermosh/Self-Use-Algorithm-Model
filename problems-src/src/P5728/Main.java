package P5728;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StreamTokenizer;
import java.util.Arrays;

public class Main {

	public static void main(String[] args) throws IOException {
		// TODO 自动生成的方法存根
		Read in = new Read();
		int n=in.nextInt();
		int num=0;
		boolean a=false;
		int [][] score = new int [n][4];
		for(int i=0;i<n;i++) {
			score[i][0]=in.nextInt();
			score[i][3]+=score[i][0];
			score[i][1]=in.nextInt();
			score[i][3]+=score[i][1];
			score[i][2]=in.nextInt();
			score[i][3]+=score[i][2];
		}
		for(int i=0;i<n-1;i++) {
			for(int j=i+1;j<n;j++) {
				a=true;
				if(Math.abs(score[i][3]-score[j][3])<=10 && Math.abs(score[i][0]-score[j][0])<=5 && Math.abs(score[i][1]-score[j][1])<=5 && Math.abs(score[i][2]-score[j][2])<=5) {
					num++;
				}
			}
		}
		System.out.println(num);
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