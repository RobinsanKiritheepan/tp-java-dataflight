// j'ai cree la classe comme definis dans UML, j'ai retourner tout les variable private pour le tester dans le main 
/*
 cette classe est une representation d'un aeroport, elle contient les informations suivantes
    - le code IATA de l'aeroport
    - le nom de l'aeroport
    - le pays de l'aeroport
    - la latitude de l'aeroport
    - la longitude de l'aeroport
 */
public class Aeroport {
    private String IATA;
    private String Name;
    private String country;
    private double latitude;
    private double longitude;

    public Aeroport(String IATA, String Name, String country, double latitude, double longitude) {
        this.IATA = IATA;
        this.Name = Name;
        this.country = country;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    @Override  // Sa permet de overide la methode toString() pour afficher les informations de l'objet Aeroport
    public String toString() {
        return "Aeroport{" + "IATA=" + IATA + ", Name=" + Name + ", country=" + country +", latitude=" + latitude + ", longitude=" + longitude +'}';
    }

    /* Je calcule la distance entre les Aeroport 
       par exemple si on met Aeroport1.calculDistance(Aeroport2)
       on aura : 
           this = Aeroport1
           a = Aeroport2
    */ 
    
    public double calculDistance(Aeroport a) {
        double theta1 = Math.toRadians(this.latitude); //on convertir en radian car on va utilsier cos 
        double theta2 = Math.toRadians(a.latitude);
        double phi1 = Math.toRadians(this.longitude);
        double phi2 = Math.toRadians(a.longitude);

        return Math.pow(theta2 - theta1, 2) //Math.pow permet de dire on met la difference au carree 
            + Math.pow(
                (phi2 - phi1) * Math.cos((theta2 + theta1) / 2.0),
                2
            );
    }

    public double getLongitude() {
        return longitude;
    }

    public double getLatitude() {
        return latitude;
    }   

    public String getIATA() {
        return IATA;
    }

    

}
