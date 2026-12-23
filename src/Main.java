import java.io.BufferedReader;
import java.io.FileReader;

/**
 * Teste en console la recherche d’aéroports et la lecture des vols d’Orly
 * à partir des fichiers locaux, sans appeler l’API.
 */
public class Main {
    public static void main(String[] args) {

        //j'ai cree la classe (Objet) Aeroport pour tester si sa marche bien 
        Aeroport aeroport = new Aeroport(
            "CDG",
            "Charles-de-Gaulle",
            "France",
            49.0,
            2.55
        );
        //test de fonctionnement de l'objet Aeroport
        System.out.println(aeroport);

  
        // pour tester le class World
        World world = new World("data/airport-codes_no_comma.csv");

        //pour tester la methode calculDistance 
        Aeroport premier = world.getList().get(0);
        Aeroport deuxieme = world.getList().get(1);

        System.out.println(premier); //affiche premier objets aeropport
        System.out.println(deuxieme); //affiche deuxieme objets aeropport

        System.out.println("Norme : " + premier.calculDistance(deuxieme));

        // on compare le meme
        System.out.println("Même aéroport : " + premier.calculDistance(premier));

        //c'est pour tester la methode findNearestAirport
        String result = world.findNearestAirport(world.getList(), 48.866, 2.316);
        System.out.println("L'aéroport le plus proche est : " + result);
        
        //test de la fonction findByCode
        System.out.println("Objet Aeroport : " + world.findByCode("ORY"));

        // test de la classe JsonFlightFiller
        try {
            BufferedReader br = new BufferedReader(
                new FileReader("data/JsonOrly.txt"));

            String test = br.readLine();

            JsonFlightFiller jsonFlightFiller = new JsonFlightFiller(test, world);

            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}