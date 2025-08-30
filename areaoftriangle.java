package javaprogramscom.codegnan.fundamentals;

import java.util.Scanner;

public class areaoftriangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter length");
		int length=scanner.nextInt();
		System.out.println("enter breadth");
		int breadth=scanner.nextInt();
		System.out.println("enter height");
		int height=scanner.nextInt();
		double area=length*breadth*height;
		System.out.println("Area of Triangle is : "+area);
		scanner.close();
			}
		}
