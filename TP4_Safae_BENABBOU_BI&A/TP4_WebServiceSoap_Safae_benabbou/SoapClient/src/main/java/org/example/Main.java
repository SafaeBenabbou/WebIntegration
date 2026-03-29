package org.example;

import com.example.client.ICalculatrice;
import com.example.client.CalculatriceImpService;

public class Main {
    public static void main(String[] args) {
        System.out.println("Démarrage du client SOAP...");

        CalculatriceImpService service = new CalculatriceImpService();
        ICalculatrice port = service.getCalculatriceImpPort();

        double sum = port.add(50, 40);
        System.out.println("La somme est : " + sum);

        double product = port.multiply(6, 7);
        System.out.println("Le produit est : " + product);

        double diff = port.subtract(20, 8);
        System.out.println("La différence est : " + diff);

        double quotient = port.divide(100, 5);
        System.out.println("Le quotient est : " + quotient);
    }
}