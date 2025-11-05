package com.cinema.main;

import com.cinema.service.impl.CalculatriceImpl;
import javax.xml.ws.Endpoint;

public class ServicePublisher {
    public static void main(String[] args) {
        // Ports à essayer (le premier disponible sera utilisé)
        int[] ports = {8081, 8082, 8083, 9090, 9999, 8080};

        System.out.println(" Démarrage du service web Calculatrice...");
        System.out.println(" Recherche d'un port disponible...");

        for (int port : ports) {
            String url = "http://localhost:" + port + "/calculatrice";

            System.out.println(" Tentative de publication sur le port " + port + "...");

            try {
                // Publier le service web
                Endpoint endpoint = Endpoint.publish(url, new CalculatriceImpl());

                // Vérifier si la publication a réussi
                if (endpoint.isPublished()) {
                    System.out.println("=" .repeat(50));
                    System.out.println(" SERVICE WEB ACTIF!");
                    System.out.println("=" .repeat(50));
                    System.out.println(" URL du service : " + url);
                    System.out.println(" WSDL disponible : " + url + "?wsdl");
                    System.out.println("️  Testez avec : http://localhost:" + port + "/calculatrice?wsdl");
                    System.out.println("=" .repeat(50));
                    System.out.println(" Opérations disponibles :");
                    System.out.println("   • Addition: a + b");
                    System.out.println("   • Soustraction: a - b");
                    System.out.println("   • Multiplication: a * b");
                    System.out.println("   • Division: a / b");
                    System.out.println("=" .repeat(50));
                    System.out.println("\n  Appuyez sur Ctrl+C pour arrêter le service...");

                    // Garder le service actif
                    keepServiceAlive();
                    break; // Sortir de la boucle si réussi

                } else {
                    System.out.println("X Échec de la publication sur le port " + port);
                }

            } catch (Exception e) {
                if (e.getMessage().contains("Address already in use")) {
                    System.out.println("X Port " + port + " déjà occupé, essai suivant...");
                } else {
                    System.out.println("X Erreur sur le port " + port + ": " + e.getMessage());
                }
            }
        }
    }

    /**
     * Méthode pour garder le service actif
     */
    private static void keepServiceAlive() {
        try {
            // Créer un objet de verrouillage pour maintenir le thread actif
            Object lock = new Object();
            synchronized (lock) {
                while (true) {
                    lock.wait();
                }
            }
        } catch (InterruptedException e) {
            System.out.println("\n Service arrêté par l'utilisateur");
        }
    }
}