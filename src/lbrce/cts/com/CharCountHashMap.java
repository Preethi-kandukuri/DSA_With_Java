package lbrce.cts.com;
import java.util.*;


public class CharCountHashMap {
	public static void main(String args[]) {
		// TODO Auto-generated method stub
	Scanner sc=new Scanner(System.in);
	java.lang.String str=sc.next();
	str=str.toLowerCase();
    HashMap<Character,Integer> hmap=new HashMap<>();
    char[] charArray=str.toCharArray();
    for(char c: charArray) {
    	
        hmap.put(c,hmap.getOrDefault(c, 0)+1);
      
	}
    for(Map.Entry<Character,Integer> entry: hmap.entrySet())
    	
     System.out.println(entry.getKey()+" : "+entry.getValue());
}
}
