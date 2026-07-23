public class Factors {
    public static void main(StringOne[] args) {
        int a = 40;
        int fac = 1;

        while (fac < a / 2) {
            if (a % fac == 0) {
                System.out.println(fac);
            }
            fac++;
        }

    }
}
