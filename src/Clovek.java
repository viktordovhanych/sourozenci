import java.util.ArrayList;

public class Clovek {
    private String name;
    private int age;
    private String gender;
    private ArrayList<String>sourozenci;


    public Clovek(String name, int age, String gender) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        sourozenci = new ArrayList<>();
    }

    public void addSourozenci(String sourozenec) {
        sourozenci.add(sourozenec);
    }

    public int getPocetSourozenci() {
        return sourozenci.size();
    }

    public String getSourozenci() {
        return sourozenci.toString();
    }

}
