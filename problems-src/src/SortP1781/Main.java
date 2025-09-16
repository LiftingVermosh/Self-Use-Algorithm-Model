package SortP1781;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws IOException {
        OutputStreamWriter OSW = new OutputStreamWriter(System.out);
        PrintWriter pr = new PrintWriter(OSW);
        Scanner in = new Scanner(System.in);
        int n = in.nextInt(), maxlength = Integer.MIN_VALUE, resp = -1;
        in.nextLine();
        String[] vote = new String[n];
        int[] canditites = new int[n];
        for (int i = 0; i < n; i++) {
            vote[i] = in.nextLine();
            canditites[i] = vote[i].length();
            maxlength = Math.max(maxlength, canditites[i]);
        }
        in.close();
        char[] res = new char[maxlength];
        Arrays.fill(res, '0');
        for (int i = 0; i < n; i++) {
            if (canditites[i] == maxlength) {
                char[] s = vote[i].toCharArray();
                for (int j = 0; j < maxlength; j++) {
                    if (s[j] > res[j]) {
                        res = s;
                        resp = i+1;
                        break;
                    } else if (s[j] < res[j]) {
                        break;
                    }
                }
            }
        }
        pr.println(resp);
        String s = new String(res);
        pr.println(s);
        pr.flush();
    }

    public static class Read {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StreamTokenizer tk = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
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