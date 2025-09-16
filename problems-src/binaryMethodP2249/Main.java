package binaryMethodP2249;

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
        int n = in.nextInt(), m = in.nextInt(), res = 0;
        int[] nums = new int[n];
        int[] inquire = new int[m];
        for (int i = 0; i < n; ++i) {
            nums[i] = in.nextInt();
        }
        for (int j = 0; j < m; ++j) {
            inquire[j] = in.nextInt();
            res = BinarySearch(nums, inquire[j]);
            pw.print(res + " ");
        }
        in.close();
        pw.flush();
    }

    private static int BinarySearch(int[] nums, int target) {
        int l = 0, r = nums.length - 1;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (target < nums[mid]) {
                r = mid - 1;
            } else if (target > nums[mid]) {
                l = mid + 1;
            } else {
                int firstOccurrence = findFirstOccurrence(nums, l, mid, target);
                return firstOccurrence + 1;
            }
        }
        return -1; 
    }

    public static int findFirstOccurrence(int[] nums, int l, int r, int target) {
        while (l<r) {
            int mid =l+(r-l)/2;
            if (nums[mid] == target) {
                r=mid;
            } else {
                l=mid+1;
            }
        }
        return l;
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