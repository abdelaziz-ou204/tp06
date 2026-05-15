package tp06;

import java.util.*;

public class treeMap {

    public static void main(String[] args) {

        TreeMap<Integer, String> etudiants = new TreeMap<>();

        etudiants.put(101, "Ahmed");
        etudiants.put(120, "Sara");
        etudiants.put(99, "Ali");

        System.out.println(etudiants);

        System.out.println("Premier : " + etudiants.firstEntry());

        System.out.println("Dernier : " + etudiants.lastEntry());

        System.out.println(etudiants.tailMap(100));
    }
}