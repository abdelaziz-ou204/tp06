package tp06;

import java.util.ArrayList;

class Livre {

    String isbn;
    String titre;
    String auteur;
    int annee;

    public Livre(String isbn, String titre, String auteur, int annee) {

        this.isbn = isbn;
        this.titre = titre;
        this.auteur = auteur;
        this.annee = annee;
    }
}

public class livre {

    public static void main(String[] args) {

        ArrayList<Livre> livres = new ArrayList<>();

        livres.add(new Livre("1", "la vie belle", "charlok", 1992));
        livres.add(new Livre("2", "la lumier", "monsif", 2002));
        livres.add(new Livre("3", "information", "doha", 1999));

        System.out.println("Liste des livres :");

        for(Livre l : livres) {

            System.out.println(
                l.isbn + " " +
                l.titre + " " +
                l.auteur + " " +
                l.annee
            );
        }

        System.out.println("\nRecherche :");

        for(Livre l : livres) {

            if(l.titre.equals("Python")) {

                System.out.println(
                    l.isbn + " " +
                    l.titre + " " +
                    l.auteur + " " +
                    l.annee
                );
            }
        }
        
        for(int i = 0; i < livres.size(); i++) {

            if(livres.get(i).isbn.equals("1")) {

                livres.remove(i);
            }
        }

        System.out.println("\nAprès suppression :");

        for(Livre l : livres) {

            System.out.println(
                l.isbn + " " +
                l.titre + " " +
                l.auteur + " " +
                l.annee
            );
        }
        System.out.println("nouvelle liste des livres :");
        System.out.println(livres);

    }
}

