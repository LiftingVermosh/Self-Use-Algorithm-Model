package FunctionP5742;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO 自动生成的方法存根
		Scanner in = new Scanner(System.in);
		int n = in.nextInt(),i=0;
		in.nextLine();
		Student [] students = new Student[n];
		while(i<n) {
//			students[i].StuCode=in.next();
//			students[i].Academic=in.nextInt();
//			students[i].Quality=in.nextInt();
			students[i]=new Student(in.next(),in.nextInt(),in.nextInt());
			if(students[i].Academic+students[i].Quality>140 && students[i].Academic*7+students[i].Quality*3>=800) {
				students[i].attribute="Excellent";
			}else {
				students[i].attribute="Not excellent";
			}
			++i;
		}
		for(Student r:students) {
			System.out.println(r.attribute);
		}
	}

	public static class Student{
		String StuCode,attribute;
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
