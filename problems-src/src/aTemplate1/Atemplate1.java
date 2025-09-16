package aTemplate1;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.Scanner;

public class Atemplate1 {
	public static void main(String [] args)throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Scanner in = new Scanner(System.in);
		
		in.close();
		pw.flush();
	}
}
