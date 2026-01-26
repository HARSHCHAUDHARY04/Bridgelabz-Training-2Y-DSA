import java.util.Scanner;

public class SplitCompare {
    static int length(String s) {
        int c = 0;
        try {
            while (true) {
                s.charAt(c++);
            }
        } catch (Exception e) {
            return c - 1;
        }
    }

    static String[] customSplit(String s) {
        int n = length(s);
        int count = 1;
        for (int i = 0; i < n; i++) if (s.charAt(i) == ' ') count++;

        int[] idx = new int[count + 1];
        int k = 0;
        idx[k++] = -1;
        for (int i = 0; i < n; i++) if (s.charAt(i) == ' ') idx[k++] = i;
        idx[k] = n;

        String[] words = new String[count];
        for (int i = 0; i < count; i++) {
            String w = "";
            for (int j = idx[i] + 1; j < idx[i + 1]; j++) w += s.charAt(j);
            words[i] = w;
        }
        return words;
    }

    static boolean compare(String[] a, String[] b) {
        if (a.length != b.length) return false;
        for (int i = 0; i < a.length; i++) {
            if (!a[i].equals(b[i])) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();

        String[] a = customSplit(text);
        String[] b = text.split(" ");

        System.out.println(compare(a, b));
    }
}
