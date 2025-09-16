package SortP1923;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.Arrays;

public class Main {

	public static void main(String[] args) throws IOException{
		// TODO 自动生成的方法存根
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int n = in.nextInt();
		int k = in.nextInt();
		int [] arr = new int [n];
		while(n>0) {
			arr[--n]=in.nextInt();
		}
//		MargeSort(arr,0,arr.length-1);
		Arrays.sort(arr);
		pw.print(arr[k+1]);
		pw.flush();
	}
	public static int [] MargeSort(int [] arr,int l,int r) {
		if(l==r) {
			return new int [] {arr[l]};
		}
		int mid=(r+l)/2;
		int [] lefta=MargeSort(arr,l,mid);
		int [] righta=MargeSort(arr,mid+1,r);
		int [] newnum=new int[lefta.length+righta.length];
		int m=0,i=0,j=0;
		while(i<lefta.length && j<righta.length) {
			newnum[m++]=lefta[i]<righta[j]?lefta[i++]:righta[j++];
		}
		while(i<lefta.length) {
			newnum[m++]=lefta[i++];
		}
		while(j<righta.length) {
			newnum[m++]=righta[j++];
		}
		return newnum;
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
