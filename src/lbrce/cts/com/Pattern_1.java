package lbrce.cts.com;
import java.util.*;
public class Pattern_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     Scanner sc=new Scanner(System.in);
     int n=sc.nextInt();
     for(int i=1;i<=n;i++) {
    	 for(int j=0;j<i;j++) {
    		 System.out.print((i+j)%2+" ");
    	 }
    	 System.out.println();
     }
	}
}
/*
 
1 
0 1 
1 0 1 
0 1 0 1 
1 0 1 0 1 
 
 */
