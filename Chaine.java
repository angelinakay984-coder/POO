public class Chaine{
    public static void main(String[] args){
        StringBuffer vtx= new StringBuffer();
        vtx.append("un textte");
        String s1=vtx.toString();
        String s2=vtx.substring(4,7);
        System.out.println(vtx);
        System.out.println(s1);
        System.out.println(s2);
    }
}