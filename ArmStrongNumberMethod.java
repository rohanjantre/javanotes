import java.util.*;
public class ArmStrongNumberMethod {
    public static void main(StringOne[] args) {
        Scanner sc = new Scanner(System.in);  //153,370
        System.out.print("Enter number to check Armstrong or not :");
        int a = sc.nextInt();
        if(IsArmstorng(a)){
            System.out.println("this is the ArmStrong number");
        }else{
            System.out.println("this is not the Armstorg number");
        }
        sc.close();
    }
    public static boolean IsArmstorng(int num){
       int count = Count(num);
       int sum =0;
       for(int i=num;i!=0;i/=10){
        sum = sum + Power(i%10,count);
       }
      return sum == num;
    }

    public static int Count(int num) {
        int ct = 0;
        for (int i = num; i != 0; i /= 10) {
            ct++;
        }
        return ct;
    }
  
    public static int Power(int num, int ct){
      int pow = 1;
      while (ct>0) {
        pow = pow * num;
        ct--;
      }
      return pow;
    }

}
