import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class RosalindProblemGC {
   public static void main(String[] args) throws FileNotFoundException {
      File file = new File("rosalind_gc.txt");
      Scanner input = new Scanner(file);
      String id = "";
      double maxGC = -1.0;
      String maxID = "";
      StringBuilder sequence = new StringBuilder();
      
      while (input.hasNextLine()) {
         String line = input.nextLine();
         
         if (line.startsWith(">")) {
            if (!id.isEmpty()) {
               double currentGC = gcContent(sequence.toString());   
               if (currentGC > maxGC) {
                  maxGC = currentGC;
                  maxID = id;
               }
            }
            id = (line.substring(1));
            sequence.setLength(0);
         } else {
            sequence.append(line);
         }
      }
      if (!id.isEmpty()) {
         double currentGC = gcContent(sequence.toString());   
            if (currentGC > maxGC) {
               maxGC = currentGC;
               maxID = id;
            }
      }
      System.out.println(maxID + "\n" + maxGC);
      input.close(); 
   }
   
   public static double gcContent(String dna) {
      double gcCounter = 0;
      
      for (int i = 0; i < dna.length(); i++) {
         switch (dna.charAt(i)) {
            case 'G', 'C' -> gcCounter+= 1;
         }
      }
      return (gcCounter / dna.length()) * 100;
   }
}