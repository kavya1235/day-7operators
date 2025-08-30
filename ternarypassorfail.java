package javaprogramscom.codegnan.fundamentals;

import java.util.Scanner;

public class ternarypassorfail {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter Marks :");
		int Marks=scanner.nextInt();
		String result=Marks>=36?"pass":"Fail";
		System.out.println(result);
		scanner.close();

	}

}
