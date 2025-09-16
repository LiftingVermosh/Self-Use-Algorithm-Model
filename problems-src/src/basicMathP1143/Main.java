package basicMathP1143;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {
	public static void main(String [] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Scanner in = new Scanner(System.in);
		int preRadix = in.nextInt();
		in.nextLine();
		String Nums = in.nextLine();
		int afterRadix = in.nextInt();
		int num=Integer.parseInt(Nums, preRadix);
		pw.println(Integer.toString(num,afterRadix).toUpperCase());
		in.close();
		pw.flush();
	}
}
