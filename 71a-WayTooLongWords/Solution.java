import java.util.Scanner;

public class Solution{
  public static void main(String[] args){
    
    Scanner sc = new Scanner(System.in);

    int n = sc.nextInt();

    for(int i = 0; i < n; i++){
      String words = sc.next();

      if(words.length() > 10){
        System.out.println(
            words.charAt(0) + 
            String.valueOf(words.length() - 2) + 
            words.charAt(words.length() - 1)
            );
      }else{
        System.out.println(words);
      }
    }
    sc.close();
  }
}
