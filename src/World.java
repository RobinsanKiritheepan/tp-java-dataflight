/*
  Word est une classe qui prend une fichier .csv contenant la liste des aeroport,
  dans le UML, j'ai vue que sa contiens plusieurs methode :
  - World()
  - findByCode()
  - findNearestAirport()
  - getList()
  - main()
  - distance() une methode private
  je donnerai le detail de chaque methode au dessus des methodes.
 */

import java.io.BufferedReader;
import java.util.ArrayList;
import java.io.FileReader;

public class World
{
    // creation de liste seulement les objets Aeroport sont autoriser dans la liste
    private ArrayList<Aeroport> list = new ArrayList<Aeroport>();

    public World(String fileName) {
        try {
            // creation d'un BufferedReader pour lire le fichier .csv
            BufferedReader buf = new BufferedReader(new FileReader(fileName));
            String s = buf.readLine(); // lire la premiere ligne du fichiers

            while (s != null) {
                s = s.replaceAll("\"", ""); // enleve les guillemets qui separent les champs de donnees GPS
                String fields[] = s.split(","); // une bonne idee : placer un point d'arret ici pour du debuggage.

                if (fields[1].equals("large_airport")) {
                    // on recupere les champ qui nous interesse dans le tableau
                    String IATA = fields[9];
                    String name = fields[2];
                    String country = fields[5];
                    double latitude = Double.parseDouble(fields[12].trim());
                    double longitude = Double.parseDouble(fields[11].trim());

                    //on creer un objet aeroport avec les valeur pris dans le tableau 
                    Aeroport aeroport = new Aeroport(
                        IATA, name, country, latitude, longitude
                    );

                    list.add(aeroport); // on met dans list les objets 
                }

                s = buf.readLine();
            }
            System.out.println(list.size() + " aéroports chargés");  //juste pour tester le constructeur 
        }
        catch (Exception e) {
            System.out.println("Maybe the file isn't there ?");
            System.out.println(list.get(list.size() - 1));
            e.printStackTrace();
        }
    }

    //methode demander dans le UML permet de recuperer la liste des objets aeroport
    public ArrayList<Aeroport> getList() 
    {
        return list;
    }

    //la methode qui permet de calculer la distance avec les points 

    private double distance(double longitude1, double latitude1,double longitude2, double latitude2) 
    {
        double theta1 = Math.toRadians(latitude1);
        double theta2 = Math.toRadians(latitude2);
        double phi1 = Math.toRadians(longitude1);
        double phi2 = Math.toRadians(longitude2);

        return Math.pow(theta2 - theta1, 2) + Math.pow((phi2 - phi1) * Math.cos((theta2 + theta1) / 2.0),2);
    }

   // la methode permet trouver l'aeroport le plus proche d'un point GPS (latitude, longitude) dans la liste des aeroport

    public String findNearestAirport(ArrayList<Aeroport> list, double latitude, double longitude) {
        double minDistance = Double.MAX_VALUE;
        int n = 0;
        String nearestAirport = "";

        while (n < list.size()) {
            double currentDistance = distance(longitude,latitude,list.get(n).getLongitude(),list.get(n).getLatitude());
            
            if (currentDistance < minDistance) {
                minDistance = currentDistance;
                nearestAirport = list.get(n).getIATA();  //Algo basique pour trouver le plus proche aeroport, on compare la distance de chaque aeroport avec le point GPS et on garde le plus petit distance et l'aeroport correspondant
            }

            n++;
        }

        return nearestAirport;
    }

    //methode qui prend le code IATA par exemple ORY puis retour Objet (class) Aeroport

    public Aeroport findByCode(String code) {
        int i = 0;

            while (i < list.size()) {
            Aeroport aeroport = list.get(i);
            String IATA = aeroport.getIATA();

            if (IATA.equals(code)) {
                return aeroport;
            }

            i++;
        }

        return null;
    }

}