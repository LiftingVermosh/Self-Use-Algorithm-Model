package setP5266;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Scanner;

public class Main {
	public static void main(String [] args)throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Scanner in = new Scanner(System.in);
		int n=in.nextInt();
		HashMap<String,Integer> student = new HashMap<String,Integer>();
		in.nextLine();
		while(n-->0) {
			int type =in.nextInt();
			switch(type) {
			case 1:
				String name =in.next();
				int scores=in.nextInt();
				if(!student.containsKey(name)) {
					student.put(name,scores);
					pw.println("OK");
				}else {
					student.put(name, scores);
				}
				break;
			case 2:
				String name2 =in.next();
				if(student.containsKey(name2)) {
					pw.println(student.get(name2));
				}else {
					pw.println("Not found");
				}
				break;
			case 3:
				String name3 =in.next();
				if(student.containsKey(name3)) {
					student.remove(name3);
					pw.println("Deleted successfully");
				}else {
					pw.println("Not found");
				}
				break;
			case 4:
				pw.println(student.size());
				break;
			}
			in.nextLine();
		}
		in.close();
		pw.flush();
	}
}
