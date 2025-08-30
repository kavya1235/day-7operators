package javaprogramscom.codegnan.fundamentals;

import java.util.Scanner;

public class ternarypositiveornegative {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter number");
		int number=scanner.nextInt();
		String result =number>=0?"Postive":"Negative";
		System.out.println(result);
		scanner.close();

	}

}
