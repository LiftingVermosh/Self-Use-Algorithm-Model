package searchP1219;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Main {
    public static ArrayList<ArrayList<Integer>> res = new ArrayList<>();
    public static ArrayList<Integer> cur = new ArrayList<>();

    public static void main(String[] args) throws IOException {
        PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
        Read in = new Read();
        int n = in.nextInt();
        backTracking(n, 0);
//        Collections.sort(res, new Comparator<ArrayList<Integer>>() {
//            @Override
//            public int compare(ArrayList<Integer> list1, ArrayList<Integer> list2) {
//                int size = Math.min(list1.size(), list2.size());
//                for (int i = 0; i < size; i++) {
//                    int comparison = Integer.compare(list1.get(i), list2.get(i));
//                    if (comparison != 0) {
//                        return comparison;
//                    }
//                }
//                return Integer.compare(list1.size(), list2.size());
//            }
//        });
        for(int i=0;i<3;++i) {
        	for(int j:res.get(i)) {
        		pw.print(j+" ");
        	}
        	pw.println();
        }
        pw.println(res.size());
        in.close();
        pw.flush();
    }

    public static void backTracking(int n, int row) {
        if (cur.size() == n) {
            res.add(new ArrayList<>(cur));
            return;
        }
        for (int col = 0; col < n; ++col) {
            if (isSafe(row, col, n)) {
                cur.add(col + 1);
                backTracking(n, row + 1);
                cur.remove(cur.size() - 1);
            }
        }
    }

    public static boolean isSafe(int row, int col, int n) {
        for (int i = 0; i < row; ++i) {
            int placedCol = cur.get(i) - 1;
            if (placedCol == col || Math.abs(placedCol - col) == Math.abs(i - row)) {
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