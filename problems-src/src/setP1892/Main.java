package setP1892;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {
	public static int [] parents,rank;
	public static int n,m,res=0;
	public static void main(String [] args)throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Scanner in = new Scanner(System.in);
		n=in.nextInt();m=in.nextInt();
		in.nextLine();
		parents = new int [2003];
		rank = new int [2003];
		for(int i=1;i<=2*n;++i) {
			parents[i]=i;
			rank[i]=1;
		}
		for(int i=0;i<m;++i){
			String type =in.next();
			int a=in.nextInt(),b=in.nextInt();
			if(type.contains("F")) {
//				union(a, b);
				parents[find(a)]=find(b);
			}else {
//				union(a+n, b);
//				union(a, b+n);
				parents[find(a+n)]=find(b);
				parents[find(b+n)]=find(a);
			}
		}
        for (int i=1; i<=2*n;++i) {
            find(i); // 确保所有节点的根节点正确
        }
		for(int i=1;i<=n;++i) {
			if(parents[i]==i) {
				++res;
			}
		}
		pw.println(res);
		in.close();
		pw.flush();
	}
	public static int find(int x) {
		if(parents[x]!=x) {
			parents[x]=find(parents[x]);
		}
		return parents[x];
	}
	public static void union(int x,int y) {
		int rootx=find(x),rooty=find(y);
		if(rootx!=rooty) {
			if(rank[rootx]>rank[rooty]) {
				parents[rooty]=rootx;
			}else if(rank[rootx]<rank[rooty]) {
				parents[rootx]=rooty;
			}else {
				parents[rooty]=rootx;
				++rank[rootx];
			}
		}
	}
}
