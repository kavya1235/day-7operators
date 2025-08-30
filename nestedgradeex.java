package javaprogramscom.codegnan.fundamentals;

import java.util.Scanner;

public class nestedgradeex {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter Marks");
		int Marks=scanner.nextInt();
		char grade=(Marks>=90)?'o':(Marks>=80)?'s':(Marks>=70)?'a':(Marks>=60)?'b':(Marks>=50)?'c':(Marks>35)?'d':'f';
System.out.println("students marks :"+Marks+", grade is :" +grade);
scanner.close();
	}

}

//based on mrks dsply grade 
//mrks>=90->o
//mrks>=80-->s
//mrks>=70-->a
//mrks>=60-->b
//mrks>=50-->c
//mrks>35-->d
//mrks<=35-->f
