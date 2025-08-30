package javaprogramscom.codegnan.fundamentals;

import java.util.Scanner;

public class taxiride {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter Kilometers travelled");
		int Kilometers=scanner.nextInt();
		double fare=(Kilometers<=2)?50
					:(Kilometers<=10)?(50+(Kilometers-2)*15):(50+(8*15)+(Kilometers-10)*10);
			fare=(Kilometers>20)?fare*0.95:fare;						
		System.out.println("Fare Amount :" + fare);
		scanner.close();
	}

}
//amnt 50 for 2kms,15 for nxt 8kms,10 for 10kms,abv 20kms 5% discount