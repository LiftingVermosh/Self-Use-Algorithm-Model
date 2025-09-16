package setP2814;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Scanner;

public class Main {
	public static void main(String [] args)throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Scanner in = new Scanner(System.in);
		String father="",child="+";
		HashMap<String, String> curRela = new HashMap<String, String>();
		HashMap<String, String> finalRela = new HashMap<String, String>();
		father=in.nextLine();
		while(true) {
			if(father.equals("$")) {
				break;
			}else if(father.charAt(0)=='?') {
				Boolean hasFind=false;
				father=father.substring(1);
				String s=curRela.get(father);
//				System.out.println(father+" "+s);
				while(curRela.containsKey(s)) {
					if(finalRela.containsKey(s)) {
						pw.println(finalRela.get(s));
						hasFind=true;
						break;
					}
					s=curRela.get(s);
				}
				if(!hasFind) {
					finalRela.put(father, s);
					pw.print(father+" ");
					pw.print(s==null?father:s);
					pw.println();
				}
			}else {
				father=father.substring(1);
				child=in.nextLine();
				while(child.charAt(0)=='+') {
					child=child.substring(1);
//					System.out.println(father+" "+child);
					if(curRela.containsKey(father)) {
						curRela.put(child, curRela.get(father));
					}else {
						curRela.put(child, father);
					}
					child=in.nextLine();
				}
				father=child;
				child="0";
			}

		}
		in.close();
		pw.flush();
	}
}
