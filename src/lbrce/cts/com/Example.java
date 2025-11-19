package lbrce.cts.com;
import java.util.*;
import java.lang.*;


public class Example {

	@SuppressWarnings("resource")
	public static void main(String[] args) {
		// TODO Auto-generated method stub\
		//System.out.println("hloo Enter anything you want");
		Scanner sc=new Scanner(System.in);
		//String s=sc.next();
		//System.out.println(s);
		//System.out.println("Enter the size");
		int a=sc.nextInt();
		int b=sc.nextInt();
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println(a+" "+b);
		
		

	}

}
