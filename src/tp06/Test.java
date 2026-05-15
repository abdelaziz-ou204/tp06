package tp06;

import java.util.ArrayList;

public class Test {

    public static void main(String[] args) {

        ArrayList<Etudiant> liste = new ArrayList<>();

        liste.add(new Etudiant(1, "mohamed", 19));
        liste.add(new Etudiant(2, "abde", 20));
        liste.add(new Etudiant(3, "Ali", 22));
        liste.add(new Etudiant(4, "mostafa", 18));
        liste.add(new Etudiant(5, "amin", 21));

        // affichage
        System.out.println("Liste des étudiants :");

        for(Etudiant e : liste){

            System.out.println(
                e.id + " " +
                e.nom + " " +
                e.moyenne
            );
        }

       
        System.out.println("Recherche :");

        for(Etudiant e : liste){

            if(e.nom.equals("abde")){

                System.out.println(
                    e.id + " " +
                    e.nom + " " +
                    e.moyenne
                );
            }
        }

        // suppression par id
        for(int i=0; i<liste.size(); i++){

            if(liste.get(i).id == 3){

                liste.remove(i);
            }
        }

        // affichage après suppression
        System.out.println("\nAprès suppression :");

        for(Etudiant e : liste){

            System.out.println(
                e.id + " " +
                e.nom + " " +
                e.moyenne
            );
        }
    }
}