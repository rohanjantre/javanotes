public class AutomorphicNumber {
   public static void main(StringOne[] args) {
    int num = 6;
    int sqr = num * num;
    int count=0;
    for(int i = num; i != 0 ; i/=10){
       count++;
    }
    int pow = 1;
    for(int i = count; i>0;i--){
        pow=pow*10;
    }
    int nu = sqr%pow;
    if(nu==num){
        System.out.println("number is automorphic number");
    }else{
        System.out.println("number is not automorphic");
    }
}
}
 