import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        String[] lidi = {"Lenka", "Adam", "Maty"};

        Clovek karel = new Clovek("Karel", 12,"Men");
        Clovek julia = new Clovek("Julia", 12,"Women");

        karel.addSourozenci(lidi[0]);
        karel.addSourozenci(lidi[1]);
        julia.addSourozenci(lidi[2]);
        System.out.println(Arrays.toString(lidi));
        System.out.println("Karel má " +karel.getPocetSourozenci()+" sourozence " + karel.getSourozenci());
        System.out.println("Julia má "+julia.getPocetSourozenci()+" sourozence " + julia.getSourozenci());
    }
}