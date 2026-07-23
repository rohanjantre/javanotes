public class FacRecursion {
    public static void main(StringOne[] args) {
         System.out.println(Recursion(5));
    }

    public static int Recursion(int i ){
        if(i==0){
            return 1;
        }
        return i + Recursion(i-1);
        }
}

