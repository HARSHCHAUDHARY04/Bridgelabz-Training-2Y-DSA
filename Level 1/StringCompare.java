import java.util.Scanner;

public class StringCompare {
    static boolean compare(String s1, String s2) {
        if (s1.length() != s2.length()) return false;
        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) != s2.charAt(i)) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.next();
        String b = sc.next();

        boolean result1 = compare(a, b);
        boolean result2 = a.equals(b);

        System.out.println(result1);
        System.out.println(result2);
    }
}
