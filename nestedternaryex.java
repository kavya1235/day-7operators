package javaprogramscom.codegnan.fundamentals;

import java.util.Scanner;

public class nestedternaryex {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter Time in 24hrs Format");
		double Time=scanner.nextDouble();
		 String hours=(Time>=5 && Time<12)?"Good Morning" 
				 :Time>=12 && Time<17?"Good Afternoon"
						 :Time>=17 && Time<=22?"Good Eveninig"
								 :"Good Night";
		 System.out.println("time is :"+Time+ "and Greets :" +hours);
		 	scanner.close();
	}

}
