import java.util.Scanner;
public class RosalindProblemREVC {
   public static void main(String[] args) {
      Scanner input = new Scanner(System.in);
      String dnaStrand = input.nextLine();
      String dnaStrandReversed = new StringBuilder(dnaStrand).reverse().toString();
      StringBuilder dnaStrandReverseComplement = new StringBuilder(dnaStrandReversed);
         for (int i = 0; i < dnaStrandReverseComplement.length(); i++) {
            if (dnaStrandReverseComplement.charAt(i) == 'A') {
              dnaStrandReverseComplement.setCharAt(i, 'T'); 
            } else if (dnaStrandReverseComplement.charAt(i) == 'C') {
              dnaStrandReverseComplement.setCharAt(i, 'G'); 
            } else if (dnaStrandReverseComplement.charAt(i) == 'G') {
              dnaStrandReverseComplement.setCharAt(i, 'C'); 
            } else if (dnaStrandReverseComplement.charAt(i) == 'T') {
              dnaStrandReverseComplement.setCharAt(i, 'A');
            }

         }
      System.out.print(dnaStrandReverseComplement.toString());
      input.close();     
   }
}