public class StrongNumberMethod {
    public static void main(StringOne[] args) {
        if(isStrong(140)){
            System.out.println("the number is strong");
        }else{
            System.out.println("number is not strong");
        }
    }

    public static boolean isStrong(int num){
    int sum =0;
    for(int i=num ; i !=0; i/=10){
     sum = sum + FacNum(i%10);  
    }
    return sum == num;
    }


    public static int FacNum(int num){
      int fac = 1;
      while(num>0){
      fac = fac * num;
      num --;
      }
      return fac;
    }
}
