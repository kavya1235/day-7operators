package javaprogramscom.codegnan.fundamentals;

import java.util.Scanner;

public class ternaryleapyear {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter number");
		int number=scanner.nextInt();
		String result =number%4==0?"leap":"notleap";
		System.out.println(result);
		scanner.close();

	}

}
