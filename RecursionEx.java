public class RecursionEx {
    public static void main(StringOne[] args) {
        StartToEnd(50, 60);
    }
    public static void StartToEnd(int i,int j){
        if(i>j){
            return;
        }
        System.out.println(i);
        StartToEnd(i+1, j);
    }
}
