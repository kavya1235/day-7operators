package javaprogramscom.codegnan.fundamentals;

import java.util.Scanner;

public class nestedternarydiscountcacl {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter Amount :");
		double Amount=scanner.nextDouble();
		double discount=(Amount>=100)?0.2:(Amount>=50)?0.1:0.0;
		double discountAmount=Amount*discount;
		double remainingAmount=Amount-discount;
		double percentDiscount=discount*100;
		System.out.println("Amount after applying"+ percentDiscount+ "%discount"+remainingAmount);
		System.out.println("Discount applied:" +discountAmount);
		scanner.close();

	}

}



