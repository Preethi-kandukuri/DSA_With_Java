package lbrce.cts.com;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.lang.*;
public class UniuqeElement {
	
   public static void main(String args[]) {
	   Scanner sc=new Scanner(System.in);
	   String s=sc.next();
	   int index = -1;
       Map<Character, Integer> freqMap = new HashMap<>();

       // Count frequency of each character
       for (int i = 0; i < s.length(); i++) {
           char c = s.charAt(i);
           int freq = freqMap.getOrDefault(c, 0);
           freqMap.put(c, freq + 1);
       }

       // Find first character with frequency = 1
       for (int i = 0; i < s.letngth(); i++) {
           if (freqMap.get(s.charAt(i)) == 1) {
               index = i;
               break;
           }
       }


	   System.out.println(index);
     }
}
