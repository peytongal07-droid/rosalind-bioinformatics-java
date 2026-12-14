import java.util.Scanner;
public class RosalindProblemIPRB {   
   public static void main(String[] args) {
       Scanner input = new Scanner(System.in); 
       double kHomozygousDominant = input.nextInt();
       double mHeterozygous = input.nextInt();
       double nHomozygousRecessive = input.nextInt();
       double populationSize = kHomozygousDominant + mHeterozygous + nHomozygousRecessive;
       System.out.print(dominantOffspringProbability(kHomozygousDominant, mHeterozygous, nHomozygousRecessive, populationSize));
       input.close();
   }

   public static double dominantOffspringProbability(double a, double b, double c, double d) {
      double m = (b / d) * ((b - 1) / (d - 1)) * 0.25;
      double n = (c / d) * ((c - 1) / (d - 1)) * 1;
      double k = (c / d) * (b / (d - 1)) * 0.5 * 2;
      return 1 - (m + n + k);
   }   
}