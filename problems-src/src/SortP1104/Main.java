package SortP1104;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		int n = in.nextInt();
		String [][][][] order = new String[61][13][32][100];
		for(int i=0;i<61;++i) {
			for(int j=0;j<13;++j) {
				for(int k=0;k<32;++k) {
					Arrays.fill(order[i][j][k]," ");
				}
			}
		}
		while(n-->0) {
			String name = in.next();
			int l=99,y=in.nextInt()-1960,m=in.nextInt(),d=in.nextInt();
			//in.nextLine();
			while(order[y][m][d][l]!=" ") {
				--l;
			}
			order[y][m][d][l]=name;
		}
		in.close();
		for(int i=0;i<61;++i) {
			for(int j=0;j<13;++j) {
				for(int k=0;k<32;++k) {
					for(int l=0;l<100;++l) {
						if(order[i][j][k][l]!=" ") {
							System.out.println(order[i][j][k][l]);
						}
					}
				}
			}
		}
	}
}
