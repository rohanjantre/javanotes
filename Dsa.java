public class Dsa {
    public static void main(StringOne[] args) {
        int a = 1234;
        while (a != 0) {
            int last = a % 10;
            System.out.println(last);
            a = a / 10;
        }
    }
}