import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;
public class RosalindProblemFIB {
   public static void main(String [] args) throws FileNotFoundException {
      File file = new File("rosalind_fib.txt");
      Scanner input = new Scanner(file);
      
      while(input.hasNextInt()) {
         long n = input.nextInt();
         long k = input.nextInt();
         System.out.println(rabbitPairs(n, k));
      }
      input.close();
   
   }
   public static long rabbitPairs(long a, long b) {
      if (a == 1 || a == 2) {
         return 1;
      }
      long twoMonthsAgo = 1;
      long oneMonthAgo = 1;
      long currentMonth = 0;
              
      for (int i = 3; i <= a; i++) {
         currentMonth = oneMonthAgo + (twoMonthsAgo * b);
         twoMonthsAgo = oneMonthAgo;
         oneMonthAgo = currentMonth;
      }
      return currentMonth;       
   }
}