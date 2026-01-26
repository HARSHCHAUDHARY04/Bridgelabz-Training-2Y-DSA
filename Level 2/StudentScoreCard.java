public class StudentScoreCard {
    static int[][] generate(int n) {
        int[][] m = new int[n][3];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < 3; j++)
                m[i][j] = 40 + (int)(Math.random() * 60);
        return m;
    }

    static double[][] calc(int[][] m) {
        double[][] r = new double[m.length][3];
        for (int i = 0; i < m.length; i++) {
            double t = m[i][0] + m[i][1] + m[i][2];
            r[i][0] = t;
            r[i][1] = Math.round((t / 3) * 100) / 100.0;
            r[i][2] = Math.round((t / 300) * 10000) / 100.0;
        }
        return r;
    }

    static char grade(double p) {
        if (p >= 90) return 'A';
        if (p >= 75) return 'B';
        if (p >= 60) return 'C';
        return 'D';
    }

    public static void main(String[] args) {
        int n = 5;
        int[][] m = generate(n);
        double[][] r = calc(m);

        for (int i = 0; i < n; i++) {
            System.out.println(m[i][0] + " " + m[i][1] + " " + m[i][2] + " " +
                    r[i][0] + " " + r[i][1] + " " + r[i][2] + " " + grade(r[i][2]));
        }
    }
}
