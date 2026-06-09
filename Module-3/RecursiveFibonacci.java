import java.util.*;

public class RecursiveFibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the nth needed fibo");
        int n = sc.nextInt();
        sc.close();

        System.out.println(fibo(n));

    }

    public static int fibo(int n) {
        if (n <= 1)
            return n;
        return fibo(n - 1) + fibo(n - 2);
    }

}
