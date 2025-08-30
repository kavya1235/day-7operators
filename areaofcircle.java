package javaprogramscom.codegnan.fundamentals;

import java.util.Scanner;

public class areaofcircle {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		
System.out.println("enter radius");
int radius=scanner.nextInt();
double area=3.14*radius*radius;
System.out.println("Area of circle is : "+area);
scanner.close();
	}

}
