import java.util.Scanner;

public class VotingCheckRandom {
    static int[] generateAges(int n) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = (int)(Math.random() * 90);
        return a;
    }

    static String[][] check(int[] age) {
        String[][] res = new String[age.length][2];
        for (int i = 0; i < age.length; i++) {
            res[i][0] = String.valueOf(age[i]);
            res[i][1] = String.valueOf(age[i] >= 18);
        }
        return res;
    }

    static void display(String[][] a) {
        for (int i = 0; i < a.length; i++) {
            System.out.println(a[i][0] + "\t" + a[i][1]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        display(check(generateAges(n)));
    }
}
