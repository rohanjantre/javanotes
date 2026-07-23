public class StarPrintRec {
    public static void main(StringOne[] args) {
        int n = 4;
        int ct =1;
        for(int i = 1;i<=n;i++){   
           
            for(int k=1;k<=n-i;k++){
                System.out.print(" ");
            }
           
            for(int j=1;j<=i;j++){
                if(ct%2==0){
                    System.out.print("1");
                }else{
                    System.out.print("0");
                }
                
                ct++;
            }
            System.out.println();
        }

    }
}