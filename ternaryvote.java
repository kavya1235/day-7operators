package javaprogramscom.codegnan.fundamentals;

import java.util.Scanner;

public class ternaryvote {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter age:");
		int age=scanner.nextInt();
		String result=age >17?"eligible to vote":"not eligible to vote";
		System.out.println(result);
		scanner.close();

	}

}
