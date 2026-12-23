import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.layout.Pane;
import javafx.scene.transform.Translate;
import javafx.scene.PerspectiveCamera; //pour la camera 
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent; //pour le deplacement de la camera avec la souris
import javafx.scene.input.PickResult;

/**
 * Ouvre la fenêtre JavaFX et gère le zoom à la souris. Un clic droit lance
 * la recherche des vols qui arrivent à l’aéroport le plus proche du clic.
 */
public class Interface extends Application {
    Translate tz = new Translate();
    private double ancienY = 0; // pour le deplacement de la camera avec la souris

    @Override
    public void start(Stage primaryStage) throws Exception{
        primaryStage.setTitle("Hello world");
        Earth root = new Earth();//Crée une Terre en exécutant son constructeur et la stocke dans la variable root
        Pane pane = new Pane(root);
        pane.setPickOnBounds(false);
        Scene ihm = new Scene(pane, 600, 400,true);
        PerspectiveCamera camera = new PerspectiveCamera(true);
        camera.setTranslateZ(-1000); //donner dans ennoncer pour l'ajout d'une camera de type PerspectiveCamera
        camera.setNearClip(0.1);
        camera.setFarClip(2000.0);
        camera.setFieldOfView(35);
        ihm.setCamera(camera);
        World w = new World("data/airport-codes_no_comma.csv"); 
        ihm.addEventHandler(MouseEvent.ANY, event -> {  // ajout d'un EventHandler pour le clique gauche 

            if (event.getEventType() == MouseEvent.MOUSE_PRESSED) {
                System.out.println("Clicked on : (" + event.getSceneX() + ", " + event.getSceneY() + ")");
                // capture X et Y quand tu clique sur la souris 

                ancienY = event.getSceneY(); // capture Y quand tu clique sur la souris
            }
            if (event.getEventType() == MouseEvent.MOUSE_DRAGGED) {

                //methode 1 : 
                
                //double nouveauY = event.getSceneY();

                //double difference = ancienY - nouveauY;

                //double nouveauZ = camera.getTranslateZ() + difference;

                //camera.setTranslateZ(nouveauZ);

                //ancienY = nouveauY;
                
                //methode 2 :
                

                double nouveauY = event.getSceneY();

                double difference = ancienY - nouveauY;

                double nouveauZ = tz.getZ() + difference;

                tz.setZ(nouveauZ);
                if (!camera.getTransforms().contains(tz)) {  // permet d’éviter d’ajouter plusieurs fois la même transformation à la caméra lors des déplacements de la souris.
                    camera.getTransforms().add(tz);
                }
                ancienY = nouveauY;

            }
        });

        ihm.addEventHandler(MouseEvent.ANY, event -> {
            if (event.getButton() == MouseButton.SECONDARY && event.getEventType()==MouseEvent.MOUSE_CLICKED){
                PickResult pickResult = event.getPickResult();
                if (pickResult.getIntersectedNode()!= null){
                    if (pickResult.getIntersectedTexCoord() != null) { //getIntersectedTexCoord() pour obtenir les coordonnées de texture 

                        double teta = 180 * (0.5 - pickResult.getIntersectedTexCoord().getY()); //calcule dans ennoncer
                        double phi = 360 * (pickResult.getIntersectedTexCoord().getX() - 0.5);

                        System.out.println("teta : " + teta);
                        System.out.println("phi : " + phi);

                        String code = w.findNearestAirport(w.getList(), teta, phi);  //utilise fonction cree pour trouver l'aéroport le plus proche 
                        Aeroport aeroport = w.findByCode(code);

                        System.out.println("Aeroport le plus proche : " + aeroport);    
                        if (aeroport != null) {
                            root.displayRedSphere(aeroport);  //affiche une boule rouge sur l'aéroport le plus proche
                            // creation de la tache pour recuperer les vols
                            FlightRequest requete = new FlightRequest(aeroport, w, root);
                            // creation d'un thread pour ne pas bloquer l'animation
                            Thread thread = new Thread(requete);
                            // le thread ne bloque pas la fermeture du programme
                            thread.setDaemon(true);
                            // lancement du thread
                            thread.start();


                        }
                    }
                }
            }
        });

        primaryStage.setScene(ihm);
        primaryStage.show();
    }
    public static void main(String[] args) {
    launch(args);
    }
}  

