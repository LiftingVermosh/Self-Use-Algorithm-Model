package StringP1914;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StreamTokenizer;
public class Main {
	public static void main(String[] args) throws IOException{
		Read in = new Read();
		int n= in.nextInt();
		in.br.readLine();
		n=n%26;
		String s = in.br.readLine();
		char [] c = s.toCharArray();
		for(int i=0;i<s.length();i++) {
			if (c[i]+n<=(int)'z') {
				c[i]=(char)(c[i]+n);
			}else {
				c[i]=(char)('a'+n+c[i]-'z'-1);
			}
		}
		System.out.println(c);
	}
    public static class Read{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer tk = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
        public int nextInt()throws IOException {
            tk.nextToken();
            return (int)tk.nval;
        }
        public long nextLong()throws IOException {
            tk.nextToken();
            return (long)tk.nval;
        }
        public double nextDouble()throws IOException {
            tk.nextToken();
            return (double)tk.nval;
        }
        public void close()throws IOException {
            br.close();
        }
    }
}
