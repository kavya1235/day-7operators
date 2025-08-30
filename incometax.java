package javaprogramscom.codegnan.fundamentals;

import java.util.Scanner;

public class incometax {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter Salary :");
		double salary=scanner.nextDouble();
		double Tax=salary<300000?salary*0.05
				:salary>=300000 && salary<=1000000?salary*0.1:salary*0.15;
				Tax=(salary>2000000)?Tax*1.0:Tax;
				System.out.println("Tax :" +Tax);
					scanner.close();	

	}

}
