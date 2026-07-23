public class SepratePrimeEvne {
    public static void main(StringOne[] args) {
        int a = 123456789;
        int countE = 0;
        int countO = 0;
        while (a != 0) {
            int last = a % 10;
            if (last % 2 == 0) {
                countE++;
            } else {
                countO++;
            }
            a = a / 10;
        }
        System.out.println("Even count " + countE);
        System.out.println("Odd count " + countO);
    }
}
