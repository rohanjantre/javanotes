import java.util.*;

public class TwistedPrime {
    public static void main(StringOne[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number to check its twited prime: ");
        int num = sc.nextInt();

        if (Isprime(num) && Isprime(Reverse(num))) {
            System.out.println("the number is twisted prime");
        } else {
            System.out.println("The Number is not twisted prime");
        }
        sc.close();
    }

    public static boolean Isprime(int num) {
        int i = 2;
        while (i <= num) {
            if (num % i == 0) {
                break;
            }
            i++;
        }
        return i == num;
    }

    public static int Reverse(int num) {
        int rev = 0;
        while (num != 0) {
            rev = rev * 10 + num % 10;
            num = num / 10;
        }
        return rev;
    }

}
