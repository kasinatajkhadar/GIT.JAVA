import java.util.Scanner;

public class binarydiv {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        long dividend = sc.nextLong();
        long divisor = sc.nextLong();

        long low = 0;
        long high = dividend;
        long ans = 0;

        while (low <= high) {

            long mid = (low + high) / 2;

            if (mid * divisor == dividend) {
                ans = mid;
                break;
            }
            else if (mid * divisor < dividend) {
                ans = mid;
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }

        System.out.println(ans);
    }
}