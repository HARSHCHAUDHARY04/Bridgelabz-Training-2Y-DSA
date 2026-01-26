import java.util.Scanner;

public class VowelConsonant2D {
    static String type(char ch) {
        if (ch >= 'A' && ch <= 'Z') ch += 32;
        if (ch >= 'a' && ch <= 'z') {
            if ("aeiou".indexOf(ch) != -1) return "Vowel";
            return "Consonant";
        }
        return "Not a Letter";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();

        String[][] res = new String[text.length()][2];
        for (int i = 0; i < text.length(); i++) {
            res[i][0] = String.valueOf(text.charAt(i));
            res[i][1] = type(text.charAt(i));
        }

        for (int i = 0; i < res.length; i++) {
            System.out.println(res[i][0] + "\t" + res[i][1]);
        }
    }
}
