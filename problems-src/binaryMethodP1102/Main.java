package binaryMethodP1102;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws IOException {
        PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
        Read in = new Read();
        int n=in.nextInt(), m=in.nextInt();
        long res = 0;
        int[] nums = new int[n];
        for (int i=0;i<n; ++i) {
            nums[i]=in.nextInt();
        }
        Arrays.sort(nums);
        for (int i=0;i<n;++i) {
            int target=nums[i]+m;
            int first=findFirstOccurrence(nums, target);
            if (first!=-1) {
                int last=findLastOccurrence(nums, target);
                res+=last-first+1;
            }
        }
        pw.println(res);
        in.close();
        pw.flush();
    }

    public static int findFirstOccurrence(int[] nums, int target) {
        int l=0, r=nums.length-1;
        while (l<=r) {
            int mid=l+(r-l)/2;
            if (target<nums[mid]) {
                r = mid - 1;
            } else if (target>nums[mid]) {
                l=mid+1;
            } else {
                if (mid==0 || nums[mid-1]!=target) {
                    return mid;
                } else {
                    r=mid-1;
                }
            }
        }
        return -1;
    }

    public static int findLastOccurrence(int[] nums, int target) {
        int l=0, r=nums.length-1;
        while (l<=r) {
            int mid =l+(r-l)/2;
            if (target<nums[mid]) {
                r=mid-1;
            } else if (target>nums[mid]) {
                l=mid+1;
            } else {
                if (mid==nums.length-1 || nums[mid+1]!=target) {
                    return mid;
                } else {
                    l=mid+1;
                }
            }
        }
        return -1;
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