package lbrce.cts.com;

import java.util.*;
import java.lang.*;

public class Palindrome {

	public static void  main(String args[]) {
		
		Scanner sc =new Scanner(System.in);
		int n=sc.nextInt();
		if(palindrome(n))
			System.out.println("Yes");
		else
			System.out.println("No");
	}
	public static boolean palindrome(int n) {
		
		int temp=n;
		int rev=0;
		while(n>0) {
			int r=n%10;
			rev=rev*10+r;
			n/=10;	
		}
		if(temp==rev)
			return true;
		else
			return false;

	}
}
