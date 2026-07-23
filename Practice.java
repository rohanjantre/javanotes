public class Practice {
    public static void main(String[] args) {
        int i = 153;

        if (Isarmstrong(i)) {
            System.out.println("Yes Armstrong number");
        } else {
            System.out.println("Not an Armstrong");
        }
        
    }

    public static boolean Isarmstrong(int num) {
        int sum = 0;
        int count = CountOfNum(num); // get digit count once

        for (int i = num; i > 0; i /= 10) {
            int last = i % 10;
            sum = sum + PowerOf(last, count);
        }

        return sum == num;
    }

    public static int PowerOf(int num, int count) {
        int pow = 1;

        while (count > 0) {
            pow = pow * num;
            count--;
        }

        return pow;
    }

    public static int CountOfNum(int num) {
        int ct = 0;

        for (int i = num; i > 0; i /= 10) {
            ct++;
        }

        return ct;
    }
}