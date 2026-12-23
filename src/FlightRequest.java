import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import javafx.application.Platform;

/**
 * Récupère en arrière-plan les arrivées de l’aéroport choisi sur Aviationstack,
 * puis demande à JavaFX d’afficher les aéroports de départ.
 */
public class FlightRequest implements Runnable {

    private Aeroport aeroport;
    private World w;
    private Earth root;

    // constructeur
    public FlightRequest(Aeroport aeroport, World w, Earth root)
    {
        this.aeroport = aeroport;
        this.w = w;
        this.root = root;
    }

    // cette methode sera executee dans un autre thread
    @Override
    public void run()
    {
        try {
            // recuperation de ma cle API
            String apiKey = System.getenv("AVIATIONSTACK_API_KEY");

            // verification de la presence de la cle
            if (apiKey == null || apiKey.isBlank()) {
                System.out.println("Cle API manquante");
                return;
            }

            // recuperation du code IATA de l'aeroport selectionne
            String code = aeroport.getIATA();

            if (code == null || !code.matches("[A-Za-z]{3}")) {
                System.out.println("Code IATA invalide");
                return;
            }

            // creation de l'URL pour recuperer les vols d'arrivee
            String url = "https://api.aviationstack.com/v1/flights?access_key="
                         + apiKey + "&arr_iata=" + code;

            // creation du client HTTP
            HttpClient client = HttpClient.newHttpClient();

            // creation de la requete HTTP
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .timeout(Duration.ofSeconds(20))
                    .GET()
                    .build();

            System.out.println("Recherche des vols pour : " + code);

            // envoi de la requete et recuperation de la reponse
            HttpResponse<String> response = client.send(
                    request, HttpResponse.BodyHandlers.ofString());

            // verification du bon fonctionnement de la requete
            if (response.statusCode() == 200) {

                // recuperation du texte JSON
                String jsonString = response.body();

                // utilisation de notre classe pour recuperer les vols
                JsonFlightFiller jsonFlightFiller =
                        new JsonFlightFiller(jsonString, w);

                // affichage du nombre de vols recuperes
                System.out.println("Nombre de vols : "
                        + jsonFlightFiller.getList().size());

                // affichage des boules jaunes sur le thread JavaFX
                Platform.runLater(() -> {
                    root.displayYellowBall(jsonFlightFiller.getList());
                });
            }
            else {
                System.out.println("Erreur HTTP : " + response.statusCode());
            }
        }
        catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        catch (Exception e) {
            System.out.println("Erreur lors de la recuperation des vols");
        }
    }
}