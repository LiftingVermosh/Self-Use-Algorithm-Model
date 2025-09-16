package bianryMethodP1024;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.LinkedList;

public class Main {
    public static int a, b, c, d;

    public static void main(String[] args) throws IOException {
        PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
        Read in = new Read();
        a = in.nextInt();
        b = in.nextInt();
        c = in.nextInt();
        d = in.nextInt();

        LinkedList<Double> res = new LinkedList<>();
        for (int i = -100; i < 101; ++i) {
            double root = searchRoot(i, i + 1);
            if (!Double.isNaN(root)) {
                res.add(root);
            }
            if (res.size() == 3) {
                break;
            }
        }
        for (double root : res) {
            pw.print(String.format("%.3f", root) + " ");
        }
        in.close();
        pw.flush();
    }

    private static double searchRoot(double l, double r) {
    	if(Math.abs(equation(l))<0.00001) {
    		return l;
    	}
        if (equation(l) * equation(r) < 0) {
            while (r - l > 0.00001) {
                double mid = l + (r - l) / 2;
                double fMid = equation(mid);
                double fLeft = equation(l);
                double fRight = equation(r);

                if (Math.abs(fMid)<0.00001) {
                    return mid;
                } else if (fMid * fLeft < 0) {
                    r = mid;
                } else if (fMid * fRight < 0) {
                    l = mid;
                }
            }
        }
        return Double.NaN; // 未找到根
    }

    public static double equation(double x) {
        return a * x * x * x + b * x * x + c * x + d;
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