import java.util.Scanner;

public class NumberFormatDemo {
    static void generate(String text) {
        Integer.parseInt(text);
    }

    static void handle(String text) {
        try {
            Integer.parseInt(text);
        } catch (NumberFormatException e) {
            System.out.println("NumberFormatException handled");
        } catch (RuntimeException e) {
            System.out.println("RuntimeException handled");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.next();
        try {
            generate(text);
        } catch (Exception e) {
            handle(text);
        }
    }
}
