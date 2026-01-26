import java.util.Scanner;

public class NestedFrequency {
    static String[] frequency(String s) {
        char[] arr = s.toCharArray();
        int[] freq = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            freq[i] = 1;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    freq[i]++;
                    arr[j] = '0';
                }
            }
        }

        int count = 0;
        for (int i = 0; i < arr.length; i++)
            if (arr[i] != '0') count++;

        String[] res = new String[count];
        int k = 0;
        for (int i = 0; i < arr.length; i++)
            if (arr[i] != '0')
                res[k++] = arr[i] + " " + freq[i];

        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        String[] r = frequency(text);
        for (String s : r) System.out.println(s);
    }
}
