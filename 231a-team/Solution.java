import java.util.Scanner;

public class Solution{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    // total no of problems
    int totalProblem = sc.nextInt();

    // store how much you want to store
    int count = 0;

    for(int i = 0; i < totalProblem; i++){
      // inputs
      int p = sc.nextInt();
      int v = sc.nextInt();
      int t = sc.nextInt();
      
      if( p + v + t >= 2){
        count++;
      }
    }

    System.out.println(count);
    sc.close();
  }
}
