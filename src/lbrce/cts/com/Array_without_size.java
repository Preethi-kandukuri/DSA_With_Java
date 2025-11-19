package lbrce.cts.com;

import java.util.Arrays;
import java.util.Scanner;

public class Array_without_size {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String[] str=sc.nextLine().split(" ");
		int[] a = new int[str.length];
		for(int i=0;i<str.length;i++){
			a[i]=Integer.parseInt(str[i]);
		}
		Arrays.sort(a);
		System.out.println(Arrays.toString(a));
		

	}

}
