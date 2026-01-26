import java.util.Scanner;

public class BMICalculator {
    static String[][] calculate(double[][] data) {
        String[][] res = new String[10][4];
        for (int i = 0; i < 10; i++) {
            double weight = data[i][0];
            double heightM = data[i][1] / 100;
            double bmi = weight / (heightM * heightM);
            String status;
            if (bmi < 18.5) status = "Underweight";
            else if (bmi < 25) status = "Normal";
            else if (bmi < 30) status = "Overweight";
            else status = "Obese";
            res[i][0] = String.valueOf(data[i][1]);
            res[i][1] = String.valueOf(weight);
            res[i][2] = String.format("%.2f", bmi);
            res[i][3] = status;
        }
        return res;
    }

    static void display(String[][] r) {
        for (int i = 0; i < r.length; i++) {
            System.out.println(r[i][0] + "\t" + r[i][1] + "\t" + r[i][2] + "\t" + r[i][3]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[][] data = new double[10][2];
        for (int i = 0; i < 10; i++) {
            data[i][0] = sc.nextDouble();
            data[i][1] = sc.nextDouble();
        }
        display(calculate(data));
    }
}

