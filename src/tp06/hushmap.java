package tp06;

import java.util.*;

public class hushmap {

    public static void main(String[] args) {

        HashMap<String, Double> notes = new HashMap<>();

        notes.put("Ahmed", 14.5);
        notes.put("Sara", 16.0);
        notes.put("Ali", 12.0);

        System.out.println(notes);

        System.out.println(notes.get("Sara"));

        // modification
        notes.put("Ali", 15.0);

        // suppression
        notes.remove("Ahmed");

        // moyenne
        double somme = 0;

        for(double n : notes.values()){
            somme += n;
        }

        double moyenne = somme / notes.size();

        System.out.println("Moyenne = " + moyenne);
        System.out.println(" la nouvele notes");
        System.out.println(notes);
    }
}
