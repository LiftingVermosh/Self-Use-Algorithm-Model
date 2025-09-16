package setP1621;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;

public class Main {
	public static boolean [] isPrime = new boolean [(int)1e5+1];
	public static int [] parents = new int [(int)1e5+1];
	public static int res=0;
	public static void main(String [] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int a=in.nextInt(),b=in.nextInt(),p=in.nextInt();
		for(int i=0;i<1e5+1;++i) {
			parents[i]=i;
			isPrime[i]=true;
		}
		res=b-a+1;
		eratosthenes(a, b, p);
		pw.println(res);
		in.close();
		pw.flush();
	}	
	public static void eratosthenes(int first,int end,int p) {
		int i=2;
		for(;i<Math.min(Math.sqrt(1e5),end);++i) {
			if(!isPrime[i]) {
				continue;
			}
			int k=2;
			while(i*k<=end) {
				isPrime[i*k]=false;
				if(i>=p) {
					if(i*(k-1)>=first && i*k<=end && find(i*(k-1))!=find(i*k)) {
						parents[find(i*k)]=find(i*(k-1));
						--res;
					}
				}
				++k;
			}

		}
	}
	
	public static int find(int x) {
		if(parents[x]==x) {
			return x;
		}
		parents[x]=find(parents[x]);
		return x;
	}
	public static class Read{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StreamTokenizer tk = new StreamTokenizer(br);
		public int nextInt() throws IOException{
			tk.nextToken();
			return (int)tk.nval;
		}		
		public long nextLong() throws IOException{
			tk.nextToken();
			return (long)tk.nval;
		}
		public double nextDouble() throws IOException{
			tk.nextToken();
			return (double)tk.nval;
		}
		public void close() throws IOException{
			br.close();
		}
	}

}

//import java.io.*;
//import java.util.*;
//
//public class Main {
//    public static boolean[] isPrime = new boolean[(int) 1e6 + 1];
//    public static int[] parents = new int[(int) 1e6 + 1];
//    public static int res;
//
//    public static void main(String[] args) throws IOException {
//        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
//        StringTokenizer st = new StringTokenizer(br.readLine());
//        int a = Integer.parseInt(st.nextToken());
//        int b = Integer.parseInt(st.nextToken());
//        int p = Integer.parseInt(st.nextToken());
//
//        Arrays.fill(isPrime, true);
//        isPrime[0]=isPrime[1]=false;
//        for (int i=2; i*i<=b;i++) {
//            if (isPrime[i]) {
//                for (int j=i*i;j<=b;j+=i) {
//                    isPrime[j] = false;
//                }
//            }
//        }
//        for (int i=a; i<=b;i++) {
//            parents[i]=i;
//        }
//        res=b-a+1;
//        for (int i=2;i<=b;i++) {
//            if (!isPrime[i] || i<p) {
//            	continue;
//            }
//            int last=-1;
//            for (int j=a;j<=b; j++) {
//                if (j%i== 0) {
//                    if (last!=-1 && find(last)!=find(j)) {
//                        union(last, j);
//                    }
//                    last=j;
//                }
//            }
//        }
//        HashSet<Integer> set = new HashSet<>();
//        for (int i=a;i<=b;i++) {
//            set.add(find(i));
//        }
//        System.out.println(set.size());
//    }
//
//    public static int find(int x) {
//        if (parents[x]!= x) {
//            parents[x] = find(parents[x]);
//        }
//        return parents[x];
//    }
//
//    public static void union(int x, int y) {
//        int rootX = find(x);
//        int rootY = find(y);
//        if (rootX != rootY) {
//            parents[rootY] = rootX;
//            res--;
//        }
//    }
//}
