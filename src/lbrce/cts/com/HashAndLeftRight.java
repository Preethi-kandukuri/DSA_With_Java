package lbrce.cts.com;

import java.util.Scanner;

public class HashAndLeftRight {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int c = 0;

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == '#' && i > 0 && i < str.length() - 1) {
                if (str.charAt(i - 1) == 'R' && str.charAt(i + 1) == 'L') {
                    c++;
                }
            }
        }

        System.out.println(c);
    }
}
