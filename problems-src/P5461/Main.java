package P5461;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StreamTokenizer;
import java.util.Arrays;

public class Main {

	public static void main(String[] args) throws IOException {
		// TODO 自动生成的方法存根
		Read in = new Read();
		int n = in.nextInt();
		int l =(int) Math.pow(2, n);
		int [][] squr = new int [l][l];	
		for(int []r:squr) {
			Arrays.fill(r,1);
		}
		AmnestyAction(squr);
		for(int []r:squr) {
			for(int i:r) {
				System.out.print(i+" ");
			}
			System.out.println();
		}
	}
	public static int [][] AmnestyAction(int [][]squr){
		int l=squr.length;
		if(l==2) {
			squr[0][0]=0;
			return squr;
		}
		l/=2;
		int [][] lu=new int[l][l],ru=new int[l][l];
		int [][] ld=new int[l][l],rd=new int[l][l];
		//左上截取
		for(int i=0;i<l;i++) {
			for(int j=0;j<l;j++) {
				lu[i][j]=0;
			}
		}
		//右上截取
		for(int i=0;i<l;i++) {
			for(int j=0;j<l;j++) {
				ru[i][j]=squr[i][l+j];
			}
		}
		//左下截取
		for(int i=0;i<l;i++) {
			for(int j=0;j<l;j++) {
				ld[i][j]=squr[l+i][j];
			}
		}
		//右下截取
		for(int i=0;i<l;i++) {
			for(int j=0;j<l;j++) {
				ld[i][j]=squr[l+i][l+j];
			}
		}
		AmnestyAction(ru);
		AmnestyAction(ld);
		AmnestyAction(rd);
		//左上复原
		for(int i=0;i<l;i++) {
			for(int j=0;j<l;j++) {
				squr[i][j]=lu[i][j];
			}
		}
		//右上复原
		for(int i=0;i<l;i++) {
			for(int j=0;j<l;j++) {
				squr[i][l+j]=ru[i][j];
			}
		}
		//左下复原
		for(int i=0;i<l;i++) {
			for(int j=0;j<l;j++) {
				squr[l+i][j]=ld[i][j];
			}
		}
		//右下复原
		for(int i=0;i<l;i++) {
			for(int j=0;j<l;j++) {
				squr[l+i][l+j]=ld[i][j];
			}
		}
		return squr;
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
