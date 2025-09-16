package margeP1908;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.Arrays;

public class Main {
	public static long [] c;
	public static int n;
	public static long ans;
    public static void main(String[] args) throws IOException {
    	PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
        n = in.nextInt();
        Node [] a = new Node[n + 1];
        c = new long [n + 1];

        for (int i = 1; i <= n; i++) {
            int val = in.nextInt();
            a[i] = new Node(val, i);
        }

        Arrays.sort(a, 1, n + 1, (x, y) -> {
        	if(x.val == y.val) {
        		return y.num - x.num;
        	}
        	return  y.val - x.val;
    	});

        for (int i = 1; i <= n; i++) {
            add(a[i].num, 1);
            ans += query(a[i].num - 1);
        }

        pw.println(ans);
        in.close();
        pw.flush();
    }

    static void add(int x, int k) {
        for (int i = x; i <= n; i += i & (-i)) {
            c[i] += k;
        }
    }

    static long query(int x) {
        long sum = 0;
        for (int i = x; i > 0; i -= i & (-i)) {
            sum += c[i];
        }
        return sum;
    }

    public static class Node {
        int val;
        int num;

        Node(int val, int num) {
            this.val = val;
            this.num = num;
        }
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