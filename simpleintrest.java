package javaprogramscom.codegnan.fundamentals;

import java.util.Scanner;

public class simpleintrest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner scanner=new Scanner(System.in);
System.out.println("enter principle");
int principle=scanner.nextInt();
System.out.println("enter Time");
int time=scanner.nextInt();
System.out.println("enter Rate");
int rate=scanner.nextInt();
int SimpleIntrest=principle*time*rate/100;
System.out.println("Simple Intrest is :"+SimpleIntrest);
int Totalamount=SimpleIntrest+principle;
System.out.println("Totalamount is :"+Totalamount);
scanner.close();
	}
}
