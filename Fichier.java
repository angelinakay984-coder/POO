public class Fichier{
    public static void main(String[] args){
        String mystring= "abcd";
        String otherstr="abcdef";
        if(mystring==otherstr)
        System.out.println("same string objet");
        if(mystring.equals(otherstr))
        System.out.println("same contents");
        if(mystring.compareTo(otherstr)<0)
        System.out.println(mystring + "smaller tham" + otherstr);
    }
}
