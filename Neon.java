public class Neon {
    public static void main(StringOne[] args) {
        int num = 17;
        int sqr = num * num;
        int a = 0;
        for (int i = sqr; i != 0; i /= 10) {
            int last = i % 10;
            a = a + last;
        }
        if (a == num) {
            System.out.println("the number is neon number");
        } else {
            System.out.println("number is not neon number");
        }
    }
}
