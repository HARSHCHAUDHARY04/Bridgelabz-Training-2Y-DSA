import java.util.Scanner;

public class CharFrequency {
    static String[][] frequency(String s) {
        int[] freq = new int[256];
        for (int i = 0; i < s.length(); i++)
            freq[s.charAt(i)]++;

        int count = 0;
        for (int i = 0; i < s.length(); i++)
            if (freq[s.charAt(i)] != 0) {
                count++;
                freq[s.charAt(i)] = 0;
            }

        String[][] res = new String[count][2];
        freq = new int[256];
        for (int i = 0; i < s.length(); i++)
            freq[s.charAt(i)]++;

        int k = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (freq[c] != 0) {
                res[k][0] = String.valueOf(c);
                res[k][1] = String.valueOf(freq[c]);
                freq[c] = 0;
                k++;
            }
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        String[][] r = frequency(text);
        for (String[] a : r)
            System.out.println(a[0] + " " + a[1]);
    }
}
