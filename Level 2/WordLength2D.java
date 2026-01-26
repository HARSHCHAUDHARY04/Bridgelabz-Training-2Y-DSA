import java.util.Scanner;

public class WordLength2D {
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

        String[] words = new String[count];
        int idx = 0;
        String w = "";
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == ' ') {
                words[idx++] = w;
                w = "";
            } else w += s.charAt(i);
        }
        words[idx] = w;
        return words;
    }

    static String[][] wordLen(String[] words) {
        String[][] arr = new String[words.length][2];
        for (int i = 0; i < words.length; i++) {
            arr[i][0] = words[i];
            arr[i][1] = String.valueOf(length(words[i]));
        }
        return arr;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();

        String[][] res = wordLen(split(text));

        for (int i = 0; i < res.length; i++) {
            System.out.println(res[i][0] + "\t" + Integer.parseInt(res[i][1]));
        }
    }
}
