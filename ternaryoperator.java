package javaprogramscom.codegnan.fundamentals;

import java.util.Scanner;

public class ternaryoperator {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("enetr your age :");
		int age=scanner.nextInt();
		String result=age>=18?"major":"minor";
		System.out.println(result);
		scanner.close();

	}//pos r neg,even r odd,leap yr or not,student pass r fail,nbr divisible by both 3and5,shopping bill is morethan 1000then apply 10%disct

}
