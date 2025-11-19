package lbrce.cts.com;
import java.util.*;

public class HashMapExmple {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<Integer,String> hmap=new HashMap<>();
		hmap.put(1, "preethi");
		hmap.put(2, "Pree");
		hmap.put(3, "preethi");
		System.out.println(hmap);
		for(Map.Entry<Integer,String> str: hmap.entrySet()) {
			System.out.println("Key Value is:"+str.getKey()+" The value is:"+str.getValue());
			
		}

		
		/* it is the program to take the input from the scanner for the hashmap */
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		sc.nextLine();
		for(int i=0;i<n;i++) {
			System.out.println("Enter key:");
			int key=sc.nextInt();
			sc.nextLine();
			System.out.println("Enter key:");
			String val=sc.next();
			sc.nextLine();
			hmap.put(key, val);		
		}
		for(Map.Entry<Integer,String> str: hmap.entrySet()) {
			System.out.println("Key Value is:"+str.getKey()+" The value is:"+str.getValue());
			
		}
		System.out.println(hmap.size());
	}


}
