package lbrce.cts.com;
import java.util.*;

public class BouquetOfRedWhiteRoses {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner src=new Scanner(System.in);
		String str=src.nextLine();
		int sc=0,wc=0,rc=0,n=str.length();
		for(int i=0;i<n;i++) {
			if(str.charAt(i)=='+')
				rc+=Character.getNumericValue(str.charAt(i+1));
			if(str.charAt(i)=='-')
				wc+=Character.getNumericValue(str.charAt(i+1));
			
		}
		sc=rc-wc;
		if(rc>wc)
			System.out.println(sc);
		else if(rc==wc)
			System.out.println(0);
		else
			System.out.println(Math.abs(sc%10));

	}

}
