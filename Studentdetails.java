package javaprogramscom.codegnan.fundamentals;

import java.util.Scanner;

public class Studentdetails {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
System.out.println("enter studnet name:");
String sname=scanner.next();
System.out.println("enter rollnumber:");
int sno=scanner.nextInt();
System.out.println("enter age:");
int age=scanner.nextInt();
System.out.println("enter grade:");
char grade=scanner.next().charAt(0);
System.out.println("Name: "+sname);
System.out.println("rollnumber: "+sno);
System.out.println("age: "+age);
System.out.println("grade: "+grade);
scanner.close();
	}

}
