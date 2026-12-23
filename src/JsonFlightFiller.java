/*
 L'API nous renvoie un fichier JSON qui contient deux parties :

 - pagination : donne le nombre de resultats
 - data : contient la liste des vols

 Chaque vol contient :
    - flight_date : date du vol
    - flight_status : etat du vol
    - departure : aeroport de depart
    - arrival : aeroport d'arrivee
    - airline : compagnie aerienne
    - flight : informations du vol
    - aircraft : informations sur l'avion
    - live : position de l'avion en temps reel

*/

/*
 * Structure de la réponse JSON de l'API Aviationstack
 *
 * Réponse JSON
 * ├── pagination {}
 * │   ├── limit
 * │   ├── offset
 * │   ├── count
 * │   └── total
 * │
 * └── data []
 *     └── Vol {}
 *         ├── flight_date
 *         ├── flight_status
 *         ├── departure {}
 *         ├── arrival {}
 *         ├── airline {}
 *         ├── flight {}
 *         ├── aircraft
 *         └── live
 *
 * {} : objet JSON
 * [] : tableau JSON
 * null : valeur non renseignée
 */

import java.util.ArrayList;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import javax.json.Json;
import javax.json.JsonReader;
import javax.json.JsonObject;
import javax.json.JsonArray;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;

/**
 * Lit les vols du tableau JSON data et crée les objets Flight. Les codes IATA
 * permettent de retrouver les aéroports dans World.
 */
public class JsonFlightFiller {

    // liste des vols recuperes dans le JSON
    private ArrayList<Flight> list = new ArrayList<Flight>();

    public JsonFlightFiller(String jsonString, World w)
    {
        try {
            // code fourni dans l'enonce
            InputStream is = new ByteArrayInputStream(
                jsonString.getBytes(StandardCharsets.UTF_8));

            JsonReader rdr = Json.createReader(is);
            JsonObject obj = rdr.readObject();
            JsonArray results = obj.getJsonArray("data");

            for (JsonObject result : results.getValuesAs(JsonObject.class)) {
                try {
                    // on recupere les informations de chaque vol
                    JsonObject airline = result.getJsonObject("airline");
                    String airLineCode = airline.getString("iata");
                    String airlineName = airline.getString("name");

                    // recuperation du numero du vol
                    JsonObject flight = result.getJsonObject("flight");

                    // Integer.parseInt() permet de convertir le numero du vol en entier
                    int number = Integer.parseInt(flight.getString("number"));
                    // recuperation des informations de depart et d'arrivee
                    JsonObject departureJson = result.getJsonObject("departure");
                    JsonObject arrivalJson = result.getJsonObject("arrival");

                    // recuperation des aeroports avec leur code IATA
                    Aeroport departure = w.findByCode(departureJson.getString("iata"));
                    Aeroport arrival = w.findByCode(arrivalJson.getString("iata"));

                    // recuperation de la date et heure de depart
                    LocalDateTime departureTime = OffsetDateTime.parse(
                    departureJson.getString("scheduled")).toLocalDateTime();

                    // recuperation de la date et heure d'arrivee
                    LocalDateTime arrivalTime = OffsetDateTime.parse(
                    arrivalJson.getString("scheduled")).toLocalDateTime();


                    // creation d'un objet Flight
                    Flight vol = new Flight(airLineCode, airlineName,
                            arrivalTime, departureTime,
                            number, arrival, departure);

                    // ajout du vol dans la liste
                    list.add(vol);



                    //System.out.println(airLineCode + " " + airlineName + " " + number); 

                    //System.out.println("Depart : " + departure);
                    //System.out.println("Arrivee : " + arrival);
                    System.out.println("Heure de depart : " + departureTime);
                    System.out.println("Heure d'arrivee : " + arrivalTime);
                }
                catch (Exception e) {
                    e.printStackTrace();
                }
            }

            // verification du nombre de vols
            System.out.println("Nombre d'enregistrements JSON : " + results.size());
            System.out.println("Nombre de vols crees : " + list.size());

            rdr.close();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    // retourne la liste des vols
    public ArrayList<Flight> getList()
    {
        return list;
    }
    
}