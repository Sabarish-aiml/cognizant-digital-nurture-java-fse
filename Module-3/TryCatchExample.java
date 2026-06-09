import java.util.Scanner;

public class TryCatchExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();

        try {
            int num3 = num1 / num2;
            System.out.println("Result: " + num3);
        } catch (Exception e) {
            System.out.println("Error: Divided by Zero");
        }
        sc.close();
    }

}