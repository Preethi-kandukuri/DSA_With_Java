package lbrce.cts.com;
import java.util.*;
public class StrongNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int sum=0,temp=n;
		for(int i=0;i<=n/2;i++) {
			sum=sum+(n%10);
		    n/=10;
		}
		if(sum==temp)
			System.out.println("YES");
		else
			System.out.println("No");
	}

}
