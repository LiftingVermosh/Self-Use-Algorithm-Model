package prefixAnddiffP1083;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;

public class Main {
    public static int n, m;
    public static int[][] waiters;

    public static void main(String[] args) throws IOException {
        PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
        Read in = new Read();
        n = in.nextInt();
        m = in.nextInt();
        int[] roomLeft = new int[n];
        waiters = new int[m][3];

        for (int i = 0; i < n; ++i) {
            roomLeft[i] = in.nextInt();
        }

        for (int i = 0; i < m; ++i) {
            waiters[i][0] = in.nextInt();
            waiters[i][1] = in.nextInt();
            waiters[i][2] = in.nextInt();
        }

        int l = 0, r = m - 1;
        int result = -1;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (check(mid, roomLeft)) {
                result = mid;
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }

        if (result == -1) {
            pw.println(0);
        } else {
            pw.println(-1);
            pw.println(result + 1);
        }

        in.close();
        pw.flush();
    }

    public static boolean check(int mid, int[] roomLeft) {
        int[] tempRoomLeft = roomLeft.clone();
        int[] diff = new int[n + 1];

        for (int i = 0; i <= mid; ++i) {
            diff[waiters[i][1]] -= waiters[i][0];
            diff[waiters[i][2]] += waiters[i][0];	
        }

        for (int i = 0; i < n; ++i) {
            tempRoomLeft[i] += diff[i];
            if (tempRoomLeft[i] < 0) {
                return false;
            }
        }

        return true;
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
