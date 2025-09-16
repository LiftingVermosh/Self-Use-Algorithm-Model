package linearTableP1996;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
        Read in = new Read();
        int n = in.nextInt(), m = in.nextInt(), index = 1, j=0;
        if (n == 1) {
            pw.println(1);
            return;
        }
        Node[] person = new Node[n];
        for (int i = 0; i < n; ++i) {
            person[i] = new Node();
            person[i].value = i + 1;
        }
        for (int i = 0; i < n; ++i) {
            person[i].next = (i + 1 != n) ? person[i + 1] : person[0];
            person[i].pre = (i != 0) ? person[(i - 1) % n] : person[n - 1];
        }
        Node p = person[0];
        while (p.next.value!= p.value) {
            if (index % m == 0) {
                p.pre.next = p.next;
                p.next.pre = p.pre;
                pw.print(p.value + " ");
                p = p.next; // 跳过被删除的节点
                index = 1; // 从下一个节点重新计数
            } else {
                p = p.next;
                index++;
            }
        }
        pw.print(p.value); // 打印最后一个节点
        in.close();
        pw.close();
    }

    public static class Node {
        public int value;
        public Node pre, next;

        public Node() {
        }

        public Node(int v) {
            this.value = v;
        }

        public Node(int v, Node p, Node n) {
            this.value = v;
            this.pre = p;
            this.next = n;
        }
    }

    public static class Read {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer tk = new StreamTokenizer(br);

        public int nextInt() throws IOException {
            tk.nextToken();
            return (int) tk.nval;
        }

        public long nextLong() throws IOException {
            tk.nextToken();
            return (long) tk.nval;
        }

        public double nextDouble() throws IOException {
            tk.nextToken();
            return (double) tk.nval;
        }

        public void close() throws IOException {
            br.close();
        }
    }
}