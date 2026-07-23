public class Recursion {
 public static void main(StringOne[] args) {
   Incresing(100,0);
 }
 public static void Incresing(int i,int j){
 if(j>i){
  return;
 }
 System.out.println(j);
 Incresing(i, j+1);
 }
}