import java.util.*;

public class NeonNumber {
    public static void main(StringOne[] args) {
        // 9,1
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number to check its Neon or not: ");
        int a = sc.nextInt();
        if (IsNeonNumber(a)) {
            System.out.println("This is the Neon number");
        } else {
            System.out.println("This is not Neon number");
        }
        sc.close();

    }

    public static boolean IsNeonNumber(int num) {
        int comp = sqr(num);// 81
        int sum = 0;
        for (int i = comp; i != 0; i /= 10) {
            sum = sum + i % 10;
        }
        return sum == num;
    }

    public static int sqr(int num) {
        int sqr = num * num;
        return sqr;
    }

}
