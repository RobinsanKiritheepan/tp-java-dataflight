import java.time.LocalDateTime;

/**
 * Regroupe le numéro et la compagnie d’un vol, ses aéroports de départ
 * et d’arrivée ainsi que les horaires prévus.
 */
public class Flight {

    private String airLineCode;
    private String airlineName;
    private LocalDateTime arrivalTime;
    private LocalDateTime departureTime;
    private int number;

    private Aeroport arrival;
    private Aeroport departure;

    // Constructeur de la classe Flight
    public Flight(String airLineCode, String airlineName,
                LocalDateTime arrivalTime, LocalDateTime departureTime,
                int number, Aeroport arrival, Aeroport departure)
    {
        this.airLineCode = airLineCode;
        this.airlineName = airlineName;
        this.arrivalTime = arrivalTime;
        this.departureTime = departureTime;
        this.number = number;
        this.arrival = arrival;
        this.departure = departure;
    } //donnee dans ennoncer dans UML

    // retourne l'aeroport d'arrivee
    public Aeroport getArrival()
    {
        return arrival;
    }

    // retourne l'aeroport de depart
    public Aeroport getDeparture()
    {
        return departure;
    }

    // permet d'afficher les informations du vol
    @Override
    public String toString()
    {
        return "Flight{" +
                "airLineCode=" + airLineCode +
                ", airlineName=" + airlineName +
                ", arrivalTime=" + arrivalTime +
                ", departureTime=" + departureTime +
                ", number=" + number +
                ", arrival=" + arrival +
                ", departure=" + departure +
                '}';
    }

    


}