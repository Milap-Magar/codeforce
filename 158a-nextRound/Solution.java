import java.util.Scanner;

public class Solution{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);

    int n = sc.nextInt();
    int k = sc.nextInt();
    int[] total = new int[n];
    // adding the values in the array
    for(int i = 0; i < n; i++){
      total[i] = sc.nextInt();
    }

    // calculating the cut-off
    int cutoff = total[k - 1];
    int count = 0;
    // calculating the numbers above the k value
    for(int x : total){
      if(x >= cutoff && x > 0){
        count++;
      }
    }
    System.out.println(count);
    sc.close();
  }
};
