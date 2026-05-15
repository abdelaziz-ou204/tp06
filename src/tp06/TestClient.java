package tp06;

import java.util.*;

class Client {
    int numero;
    String nom;

    public Client(int numero, String nom) {
        this.numero = numero;
        this.nom = nom;
    }

    public String toString() {
        return numero + " " + nom;
    }
}

public class TestClient {

    public static void main(String[] args) {

        LinkedList<Client> file = new LinkedList<>();

        file.add(new Client(1, "Ahmed"));
        file.add(new Client(2, "fatima"));
        file.add(new Client(3, "Ali"));
        file.add(new Client(4, "asma"));
        file.add(new Client(5, "younes"));
        file.add(new Client(6, "karim"));

        System.out.println(file);

        file.removeFirst();

        file.addLast(new Client(7, "Yassine"));

        System.out.println("Tête : " + file.getFirst());
    }
}