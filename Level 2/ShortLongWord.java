import java.util.Scanner;

public class ShortLongWord {
    static int length(String s) {
        int c = 0;
        try {
            while (true) s.charAt(c++);
        } catch (Exception e) {
            return c - 1;
        }
    }

    static String[] split(String s) {
        int n = length(s), count = 1;
        for (int i = 0; i < n; i++) if (s.charAt(i) == ' ') count++;

        String[] w = new String[count];
        int idx = 0;
        String t = "";
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == ' ') {
                w[idx++] = t;
                t = "";
            } else t += s.charAt(i);
        }
        w[idx] = t;
        return w;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();

        String[] w = split(text);
        String shortest = w[0], longest = w[0];

        for (int i = 1; i < w.length; i++) {
            if (length(w[i]) < length(shortest)) shortest = w[i];
            if (length(w[i]) > length(longest)) longest = w[i];
        }

        System.out.println(shortest);
        System.out.println(longest);
    }
}
