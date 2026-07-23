import java.util.Scanner;

public class StrongNumber {
    public static void main(StringOne[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number: ");
        int a = sc.nextInt();
        int temp = a;
        int sum =0;
        
        sc.close();
        while(a != 0){
            int last = a%10;
            int fac = 1;
            while(last>=1){
            fac = fac * last;
            last--;
            }
            sum = sum + fac;
            a=a/10;
        }
        if(sum == temp){
            System.out.println("the number is Strong num");
        }else{
            System.out.println("number is not Storng");
        }

       
    }
}
