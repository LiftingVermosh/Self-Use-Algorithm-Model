package FunctionP5744;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO 自动生成的方法存根
		Scanner in = new Scanner(System.in);
		int n = in.nextInt(),i=0;
		in.nextLine();
		Student [] students = new Student[n];
		while(i<n) {
			students[i]=new Student(in.next(),in.nextInt()+1,(int)Math.min(600, in.nextInt()*1.2));
			++i;
		}
		for(Student r:students) {
			System.out.println(r.StuCode+" "+r.Academic+" "+r.Quality);
		}
	}

	public static class Student{
		String StuCode;
		int Academic,Quality;
		public Student() { 
			
		}
		public Student(String StuCode,int a,int q) {
			this.StuCode=StuCode;
			this.Academic=a;
			this.Quality=q;
		}
	}
}
