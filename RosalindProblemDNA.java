import java.util.Scanner;
public class RosalindProblemDNA {
   public static void main(String[] args) {
      Scanner input = new Scanner(System.in);
      System.out.print("Enter DNA String: ");
      String s = input.nextLine();
      int counterA = 0;
      int counterC = 0;
      int counterG = 0;
      int counterT = 0;
         for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'A') {
               counterA++;
            } else if (s.charAt(i) == 'C') {
               counterC++;
            } else if (s.charAt(i) == 'G') {
               counterG++;
            } else if (s.charAt(i) == 'T') {
               counterT++;
            } 
         }
      System.out.print(counterA + " " + counterC + " " + counterG + " " + counterT);
      input.close();
   }
}