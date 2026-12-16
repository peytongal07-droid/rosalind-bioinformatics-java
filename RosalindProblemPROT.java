import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
public class RosalindProblemPROT {
   public static void main(String[] args) throws FileNotFoundException {
      File rnaFile = new File("rosalind_prot.txt");
      File codonFile = new File("rnaCodonTable.txt");
      HashMap<String, String> codonTable = loadCodons(codonFile); //call the method that populates hashmap
      
      Scanner rnaInput = new Scanner(rnaFile);
      
      while (rnaInput.hasNext()) {
         String rna = rnaInput.next();
         System.out.print(translate(rna, codonTable));
      }
      rnaInput.close();
   }
   
   public static HashMap<String, String> loadCodons(File file) throws FileNotFoundException { //method to populate hashmap
      HashMap<String, String> codonTable = new HashMap<>();
      
      Scanner input = new Scanner(file);
      
      while (input.hasNext()) {
         codonTable.put(input.next(), input.next());
      
      }
      input.close();
      
      return codonTable;
   }
    
   public static String translate(String rna, HashMap<String, String> codonTable) { //method to translate rna to protein string
      StringBuilder protein = new StringBuilder();
      
      for (int i = 0; i + 2 < rna.length(); i+= 3) {
         String codon = rna.substring(i, i + 3);
         String aminoAcid = codonTable.get(codon);
         if (aminoAcid.equals("Stop")) {
            break;
         } 
         protein.append(aminoAcid);    
      }
      
      return protein.toString();  
   }
}