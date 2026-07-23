public class PrimeNumber {
    public static void main(StringOne[] args) {
        int a = 7;
        int num = 2;
        int temp = a / 2;
        while (num <= temp) {
            if (a % num == 0) {
                break;
            }
            num++;
        }
        if (num > temp) {
            System.out.println("prime number");
        } else {
            System.out.println("not prime nubmeer");
        }
    }
}
