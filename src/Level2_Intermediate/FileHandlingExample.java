package Level2_Intermediate;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileHandlingExample {
    public static  void main(String[] args){
        Scanner sc= new Scanner(System.in);

        System.out.println("Entrez le nom du fichier à lire. : ");

        String inputFile= sc.nextLine();

        System.out.println("entrez un nom de  fichier pour ecrire les  resultats :");
     String  outputFile=sc.nextLine();
     int lineCount=0;
     int wordCount=0;

     try {
         File  file=new  File(inputFile);
         Scanner reader= new Scanner(file);
         while (reader.hasNextLine()){
             String  line=reader.nextLine();
             lineCount++;
             if (!line.trim().isEmpty()){
                 wordCount +=line.trim().split("\\s+").length;
             }
         }
         reader.close();

         FileWriter Writer=new FileWriter(outputFile);
         Writer.write("Nombre de lignes : " + lineCount +"\n");
         Writer.write("nombre de mots : " + wordCount +"\n");
         Writer.close();
         System.out.println("loperation a reussi !les resultats ont ete :" +outputFile);

     } catch (FileNotFoundException e) {
         System.out.println("Fichier introvable :");
     } catch (IOException e) {
         System.out.println("Erreur lors de lecriture dans le fichier");
     }
    }
}
