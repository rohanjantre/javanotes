
public class ArmStrongNumber {
    public static void main(StringOne[] args) {
        int a = 1634;
        int count = 0;
        int sum = 0;
        for (int i = a; i != 0; i /= 10) {
            count++;
        }

        for (int i = a; i != 0; i /= 10) {
            int last = i % 10;
            int mul = 1;
            for (int j = count; j > 0; j--) {
                mul = mul * last;
            }
            sum = sum + mul;
        }
        if (sum == a) {
            System.out.println("armstorng Number is here");
        } else {
            System.out.println("not the armstorng number");
        }
    }
}