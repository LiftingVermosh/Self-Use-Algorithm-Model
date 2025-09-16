package linearTableP1160;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
        int n = Read.nextInt();
        QueueLoc q1 = new QueueLoc(1);
        QueueLoc.dummyNode.next = q1;
        q1.pre = QueueLoc.dummyNode;

        for (int i = 2; i <= n; ++i) {
            int k = Read.nextInt();
            int p = Read.nextInt();
            insert(i, k, p);
        }

        int m = Read.nextInt();
        while (m-- > 0) {
            remove(Read.nextInt());
        }

        QueueLoc curq = QueueLoc.dummyNode.next;
        while (curq != null) {
            pw.print(curq.loc + " ");
            curq = curq.next;
        }

        Read.close();
        pw.flush();
        pw.close();
    }

    public static QueueLoc find(int v) {
        QueueLoc p = QueueLoc.dummyNode;
        while (p != null) {
            if (p.loc == v) {
                return p;
            }
            p = p.next;
        }
        return null; // 如果未找到，返回 null
    }

    public static void insert(int i, int k, int type) {
        QueueLoc curq = find(k);
        if (curq == null) {
            System.out.println("Node Located at " + k + " Not Found!");
            return;
        }

        QueueLoc newq = new QueueLoc(i);
        if (type == 0) {
            newq.pre = curq.pre;
            newq.next = curq;
            curq.pre.next = newq;
            curq.pre = newq;
        } else if (type == 1) {
            newq.next = curq.next;
            newq.pre = curq;
            if(curq.next!=null) {
                curq.next.pre = newq;
            }
            curq.next = newq;
        } else {
            System.out.println("Action Type " + type + " is Unavailable!");
        }
    }

    public static void remove(int l) {
        QueueLoc curq = find(l);
        if (curq == null) {
            return;
        }

        curq.pre.next = curq.next;
        if(curq.next!=null) {
        	curq.next.pre = curq.pre;
        }
    }
    
    public static class QueueLoc {
        public int loc;
        public QueueLoc pre, next;
        public static QueueLoc dummyNode = new QueueLoc();

        public QueueLoc() {
            this.loc = -1; // 初始化虚拟节点
            this.pre = this;
            this.next = this;
        }

        public QueueLoc(int v) {
            this.loc = v;
            this.pre = QueueLoc.dummyNode;
            this.next = null;
        }

        public QueueLoc(int v, QueueLoc p, QueueLoc n) {
            this.loc = v;
            this.pre = p;
            this.next = n;
        }
    }

    public static class Read {
        private static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        private static StreamTokenizer tk = new StreamTokenizer(br);

        public static int nextInt() throws IOException {
            tk.nextToken();
            return (int) tk.nval;
        }

        public static void close() throws IOException {
            br.close();
        }
    }
}