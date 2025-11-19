package lbrce.cts.com;
import java.util.*;
public class SortingString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		String str=sc.next();
		char[] a=str.toCharArray();
		Arrays.sort(a);
		int c=0;
		for(int i=0;i<a.length;i++) {
			if(a[i]!=str.charAt(i))
				c++;
		}
		System.out.println(c);
		

	}

}
