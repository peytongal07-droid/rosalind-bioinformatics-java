import java.util.Scanner;
public class RosalindProblemRNA {
   public static void main(String[] args) {
      Scanner input = new Scanner(System.in);
      String t = input.nextLine();
      String u = t.replace('T', 'U');
      
      System.out.print(u);
      input.close();
   }
}