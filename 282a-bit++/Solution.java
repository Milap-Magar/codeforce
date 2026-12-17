import java.util.Scanner;

public class Solution{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    
    // initally it is 0
    int X = 0;
    // taking the inital value
    int numberOfStatements = sc.nextInt();

    for (int i = 0; i < numberOfStatements; i++) {
      String statement = sc.next();
      if(statement.contains("+")){
        X++;
      }else{
        X--;
      }
    }
    
    System.out.println(X);
    sc.close();
  }
}
