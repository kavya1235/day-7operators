package javaprogramscom.codegnan.fundamentals;

import java.util.Scanner;

public class ternarydivisiblenumber {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
System.out.println("Enter a Number");
int Number=scanner.nextInt();
String result=Number%3==0 && Number%5==00?"Divisible by 3and5":"Number is not divisible by 3and5";
System.out.println(result);
scanner.close();

	}

}
