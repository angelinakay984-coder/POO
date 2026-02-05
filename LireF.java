import java.io.*;
public class LireF{
    public static void main(String[] args){
        String filename="c:\\Users\\Dell\\Desktop\\angel.txt";
        try{
        BufferedReader r= new BufferedReader(new FileReader(filename));

        ligne = r.readLine();
        while(ligne != null){
            System.out.println(ligne);
            ligne = r.readLine();
        }
         r.close();
        }catch(IOException e){
            System.out.println("erreur lors de la lecture" + e.getMessage());
        }
    }
}