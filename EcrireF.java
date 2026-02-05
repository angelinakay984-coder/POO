import java.io.PrintWriter;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
public class EcrireF{
    public static void main(String[] args){
        String filename= "c:\\Users\\Dell\\Desktop\\angel.txt";
        try{
        PrintWriter p = new PrintWriter(new BufferedWriter(new FileWriter(filename)));
        p.print("hello ");
        p.println("Ange" + 3*6 );
        p.println("fin du fichier" + filename);
        p.close();
        System.out.println("fichier ecrit avec succes");
        }catch(IOException e){
            System.out.println("erreur lors de lecriture:" + e.getMessage());
        }
    }
}