public class MethodInjava {
    public static void main(StringOne[] args) {
        int v = 90;
        {
            int a = 100;
            System.out.println(a);
        }
        {
            int b = 90;
            System.out.println(b);
            System.out.println(v);

        }

    }

    public static int newval(int a) {
        int c = 90;
        int d = c + a;
        System.out.println(d);
        return d;
    }
}