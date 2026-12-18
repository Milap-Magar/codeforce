import java.util.Scanner;
import java.lang.Math;

public class Solution{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);

    int m = sc.nextInt();
    int n = sc.nextInt();

    double total = m * n / 2;
    
    System.out.println((int) Math.floor(total));
  }
}
