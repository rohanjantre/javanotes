import java.util.*;

public class FindNumber {
    public static void main(StringOne[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        int i = sc.nextInt();

        int a = 1234567;
        while (a != 0) {
            int last = a % 10;
            if (last == i) {
                System.out.println("the Number is found");
            }else{
                System.out.println("Number is not found");
            }
            a = a / 10;
        }
        sc.close();
    }
    
}
