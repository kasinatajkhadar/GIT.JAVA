import java.util.Scanner;

public class equ {

    static long x, y;

    static long extendedgcd(long a, long b) {
        if (b == 0) {
            x = 1;
            y = 0;
            return a;
        }

        long gcd = extendedgcd(b, a % b);

        long x1 = y;
        long y1 = x - (a / b) * y;

        x = x1;
        y = y1;

        return gcd;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (sc.hasNextLong()) {
            long a = sc.nextLong();
            long b = sc.nextLong();

            long d = extendedgcd(a, b);

            System.out.println("GCD = " + d);
            System.out.println("x = " + x + ", y = " + y);
        }

        sc.close();
    }
}
