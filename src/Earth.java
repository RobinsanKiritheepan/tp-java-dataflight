import java.util.ArrayList;
import javafx.scene.shape.Sphere;
import javafx.scene.shape.Box;
import javafx.scene.transform.Rotate;
import javafx.scene.Group;
import javafx.animation.AnimationTimer;
import javafx.scene.paint.PhongMaterial;   //pour implementez un nouvel objet PhongMaterial pour la texture de la Terre
import javafx.scene.image.Image;  
import javafx.scene.paint.Color;   //pour les rond rouge pour la partie "la cerise sur le gateau"  

/**
 * Fait tourner le globe et place les points rouges pour les destinations
 * et les points jaunes pour les aéroports de départ.
 */
public class Earth extends Group {

    private Rotate ry;
    private Sphere sph;
    //private ArrayList<Sphere> yellowSphere;
    private ArrayList<Sphere> yellowSphere = new ArrayList<Sphere>(); // pour stocker les sphères jaunes représentant les aéroports
    //private Box sph; //juste pour tester la camera avec une Box au lieu d'une Sphere

    public Earth() 
    {
        sph = new Sphere(300);
        ry = new Rotate(); //crée une rotation.
        ry.setAxis(Rotate.Y_AXIS);//définit l'axe vertical.
        this.getTransforms().add(ry); //applique la rotation au groupe Earth.
        //sph = new Box(300, 300, 300);
        PhongMaterial material = new PhongMaterial();  //on cree un nouvel objet PhongMaterial pour la texture de la Terre



        AnimationTimer animationTimer = new AnimationTimer() {
            @Override
            public void handle(long time) {
                //System.out.println("Valeur de time : " + time); 

                double secondes = time / 1000000000.0; // convertit le temps en secondes car time est en nanosecondes (1 seconde = 1 000 000 000 nanosecondes)
                double angle = (secondes * 24) % 360;   
                /* 1 tour 360 donc 360/15 = 24 par seconde
                   donc sa fait 24 degrés par seconde
                   en mutipliant le nombre de secondes par 24 pour obtenir l'angle de rotation, 
                   et on suite on viens recuperer le reste de la division par 360 pour que l'angle reste compris entre 0 et 360 degrés.
                */
            
                ry.setAngle(angle); // on fait tourner la Terre autour de l'axe Y à chaque frame
            }
        };
        
        animationTimer.start();
        material.setDiffuseMap(new Image("file:data/earth_lights_4800.png")); // on charge l'image de la texture de la Terre à partir du fichier "earth_lights_4800.png" situé dans le répertoire "data"
        sph.setMaterial(material); // on applique le matériau à la sphère représentant la Terre
        this.getChildren().add(sph);
    }

    public Sphere createSphere(Aeroport a, Color color) 
    {
        Sphere boule = new Sphere(2);    // crée une sphère de rayon 2 pour représenter l'aéroport

        PhongMaterial material = new PhongMaterial(); // crée un matériau pour la sphère
        material.setDiffuseColor(color); // définit la couleur du matériau en fonction de la couleur passée
        boule.setMaterial(material); // applique le matériau à la sphère

        double R = sph.getRadius(); // récupère le rayon de la sphère représentant la Terre
        //double theta = Math.toRadians(a.getLatitude()); // convertit la latitude de l'aéroport en radiansé
        //double phi = Math.toRadians(a.getLongitude()); // convertit la longitude de l'aéroport en radians
        
        // correction de la latitude pour la texture JavaFX
        double theta = Math.asin(a.getLatitude() / 90.0);
        double phi = Math.toRadians(a.getLongitude()); // convertit la longitude de l'aéroport en radians
        
        double x = R * Math.cos(theta) * Math.sin(phi); //formule de enoncer 
        double y = -R * Math.sin(theta); 
        double z = -R * Math.cos(theta) * Math.cos(phi);

        // Positionnement de la boule aux coordonnees de l'aeroport
        boule.setTranslateX(x);
        boule.setTranslateY(y);
        boule.setTranslateZ(z);




        return boule;
    }

    public void displayRedSphere(Aeroport a)
    {
        Sphere bouleRouge = createSphere(a, Color.RED); // crée une sphère rouge pour représenter l'aéroport
        this.getChildren().add(bouleRouge);  // ajoute la sphere rouge au groupe Earth
  
    }

    // affiche les aeroports de depart avec des boules jaunes
    public void displayYellowBall(ArrayList<Flight> list)
    {
        // supprime les anciennes boules jaunes
        this.getChildren().removeAll(yellowSphere);
        yellowSphere.clear();

        // on parcourt la liste des vols
        for (Flight vol : list) {

            Aeroport departure = vol.getDeparture();

            if (departure != null) {

                Sphere bouleJaune = createSphere(departure, Color.YELLOW);

                yellowSphere.add(bouleJaune);
                this.getChildren().add(bouleJaune);
            }
        }
    }    
}
