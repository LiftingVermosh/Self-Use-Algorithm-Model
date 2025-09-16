package setP1551.UnionSet;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;

public class Main {
    public static int[] Union, Rank;

    public static void main(String[] args) throws IOException {
        PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
        Read in = new Read();
        int n = in.nextInt();
        int m = in.nextInt(); 
        int p = in.nextInt();
        Union = new int[n+1];
        Rank = new int[n+1];
        
        for (int i = 0; i <= n; i++) {
            Union[i] = i; 
            Rank[i] = 1; 
        }
        while (m-- > 0) {
            int p1 = in.nextInt();
            int p2 = in.nextInt();
            union(p1, p2);
        }
        while (p-- > 0) {
            int p1 = in.nextInt();
            int p2 = in.nextInt();
            pw.println(isConnected(p1, p2) ? "Yes" : "No");
        }

        in.close();
        pw.flush();
    }

    // 查找 && 带路径压缩
    public static int find(int x) {
        if (Union[x] != x) {
            Union[x] = find(Union[x]); // 路径压缩
        }
        return Union[x];
    }

    // 合并
    public static void union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);
        if (rootX != rootY) {
            if (Rank[rootX] > Rank[rootY]) {
                Union[rootY] = rootX; // 将秩较小的集合合并到秩较大的集合
            } else if (Rank[rootX] < Rank[rootY]) {
                Union[rootX] = rootY;
            } else {
                Union[rootX] = rootY;
                Rank[rootY]++; // 如果秩相同，合并后秩加1
            }
        }
    }
    
    public static boolean isConnected(int x, int y) {
        return find(x) == find(y);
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
