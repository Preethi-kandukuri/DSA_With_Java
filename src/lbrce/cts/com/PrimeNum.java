package lbrce.cts.com;
import java.util.*;
import java.util.Scanner.*;

public class PrimeNum {
	public static void main(String args[]) {
		
		Scanner sc=new Scanner(System.in); 
			int n=sc.nextInt();
		if(prime(n)) 
		 System.out.println("Yes");
		else
			System.out.println("No");
			
			/*---- int  flag=0;
			   for(int i=2;i<=n/2;i++) {
				if(n%i==0) {
					flag=1;
					break;
				}                                             Time Complexity==O(n)
			}
		    if(flag==0)
					System.out.println("yes");
				else
					System.out.println("No"); ---*/
	}	
	public static boolean prime(int n) {
		
			
			if(n<=1) return false;
			if(n<3) return true;
			if(n%2==0 || n%3==0) return false;          //Time Complexity==O(sqrt(N))
			for(long i=5;i*i<=n;i=i+6) {
				if(n%i==0 || n%(i+2)==0) 
					return false;

}
			return true;
			
			
			
		
		
		
	}

}
