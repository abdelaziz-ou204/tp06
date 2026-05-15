package tp06 ;
import java.util.HashSet;
import java.util.TreeSet;

public class TestSet {

    public static void main(String[] args) {

        HashSet<String> matieres = new HashSet<>();

        // ajout des matières
        matieres.add("Java");
        matieres.add("Python");
        matieres.add("Reseau");
        matieres.add("c++");

        System.out.println("Les matières :");

        for(String m : matieres) {

            System.out.println(m);
        }

        TreeSet<String> tri = new TreeSet<>();

        tri.addAll(matieres);

        System.out.println("\nLes matières triées :");

        for(String m : tri) {

            System.out.println(m);
        }
    }
}