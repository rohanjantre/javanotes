public class Palindrome {
    public static void main(StringOne[] args) {
        int i = 121;
        int j = i;
        int rev = 0;

        while (i != 0) {
            int last = i % 10;
            rev = rev * 10 + last;
            i = i / 10;
        }
        if (j == rev) {
            System.out.println("number is palindrome");
        } else {
            System.out.println("number is not palindrome");
        }
    }
}
