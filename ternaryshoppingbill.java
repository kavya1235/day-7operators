package javaprogramscom.codegnan.fundamentals;

import java.util.Scanner;

public class ternaryshoppingbill {
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);	
		System.out.println("Enter Amount");
		int Amount=scanner.nextInt();
		String result=Amount>=1000?"10% Discount is applied":"Discount not applicable";
		System.out.println(result);
		scanner.close();

	}

}
