package SortP1093;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.Arrays;

public class Main {

	public static void main(String[] args) throws IOException {
		// TODO 自动生成的方法存根
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int n = in.nextInt(),i=1;
		int [][] sc = new int [n+1][5];
		while(i<=n) {
			sc[i][1]=in.nextInt();
			sc[i][2]=in.nextInt();
			sc[i][3]=in.nextInt();
			sc[i][4]=i;
			sc[i][0]=sc[i][3]+sc[i][1]+sc[i][2];
			++i;
		}
		Arrays.sort(sc,(int [] o1,int [] o2)->{
			return o1[0]-o2[0];
		});
		for(i=n;i>n-5;--i) {
				if(sc[i][0]!=sc[i-1][0]) {
					pw.println(sc[i][4]+" "+sc[i][0]);
				}else if(sc[i][1]>sc[i-1][1]){
					pw.println(sc[i][4]+" "+sc[i][0]);
					pw.println(sc[--i][4]+" "+sc[i][0]);
				}else if(sc[i][1]<sc[i-1][1]){
					pw.println(sc[--i][4]+" "+sc[i][0]);
					pw.println(sc[++i][4]+" "+sc[i][0]);
					--i;
				}else if(sc[i][4]>sc[i-1][4]){
					pw.println(sc[--i][4]+" "+sc[i][0]);
					pw.println(sc[++i][4]+" "+sc[i][0]);
					--i;
				}else if(sc[i][4]<sc[i-1][4]){
					pw.println(sc[i][4]+" "+sc[i][0]);
					pw.println(sc[--i][4]+" "+sc[i][0]);
				}
		}
		pw.flush();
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

