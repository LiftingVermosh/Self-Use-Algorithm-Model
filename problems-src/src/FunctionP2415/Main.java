package FunctionP2415;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO 自动生成的方法存根
		Scanner in = new Scanner(System.in);
		long sum=0;
		int l=0;
		String line = in.nextLine();
        String[] numbersStr = line.trim().split("\\s+");
        
        for (int i = 0; i < numbersStr.length; i++) {
			sum+=Integer.parseInt(numbersStr[i]);
			++l;
        }
		System.out.println(sum*(long)(Math.pow(2, l-1)));
	}
}
