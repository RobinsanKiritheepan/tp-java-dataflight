# DataFlight – TP Java ENSEA

D’où viennent les vols qui arrivent dans un aéroport ? Pour ce TP, j’ai utilisé JavaFX pour afficher les aéroports sur un globe en rotation.

Un **clic droit** sur le globe sélectionne l’aéroport le plus proche du point choisi. La recherche des arrivées sur Aviationstack se fait en arrière-plan pour que le globe continue de tourner. Pour zoomer ou dézoomer, maintenez un bouton de la souris enfoncé et faites glisser la souris vers le haut ou le bas.

- **Rouge** — l’aéroport de destination sélectionné.
- **Jaune** — les aéroports de départ des vols trouvés.

![Globe centré sur l’Afrique avec la destination en rouge et les départs en jaune](image/image%20copy%203.png)

## Lancer le projet sous Linux avec OpenJDK 21

Depuis la racine du projet, dans Bash, compilez puis lancez le test hors ligne. Les bibliothèques sont déjà dans `lib/`.

```bash
bash scripts/compiler.sh
/usr/lib/jvm/java-21-openjdk/bin/java -cp "bin:lib/*" Main
```

`Main` lit `data/JsonOrly.txt` sans appeler l’API. Pour Orly, j’ai obtenu **100 enregistrements JSON et 100 objets `Flight`**. Si un aéroport de départ est absent de `World`, le vol peut quand même être créé, mais son départ n’apparaît pas sur le globe.

Pour lancer l’interface après la compilation, saisissez la clé Aviationstack à l’invite. Elle reste invisible à la saisie et la variable disparaît à la fermeture du sous-shell. Ne mettez jamais la clé dans un fichier du projet.

```bash
(
  read -rsp "Clé Aviationstack : " AVIATIONSTACK_API_KEY
  echo
  export AVIATIONSTACK_API_KEY
  /usr/lib/jvm/java-21-openjdk/bin/java --module-path lib --add-modules javafx.controls -cp "bin:lib/*" Interface
)
```

<details>
<summary>Voir un exemple de vol en JSON vers Paris-Charles de Gaulle (CDG)</summary>

Cet extrait concerne un vol vers CDG. Le test hors ligne utilise les arrivées à Orly (ORY).

![Extrait JSON mis en forme d’un vol à destination de CDG](image/image%20copy.png)

</details>

## Les classes

- `Aeroport` décrit un aéroport et `World` charge les grands aéroports du CSV pour les retrouver par code IATA ou par proximité.
- `Flight` regroupe les informations d’un vol. `JsonFlightFiller` crée les vols à partir du JSON.
- `Interface` gère la fenêtre et la souris. `Earth` fait tourner le globe et place les points de couleur.
- `FlightRequest` demande les arrivées à Aviationstack puis met à jour les départs sur le globe.
- `Main` teste les recherches d’aéroports et la lecture du fichier d’Orly en console.

## Conclusion

Ce TP m’a appris à relier les vols du JSON aux aéroports du CSV grâce aux codes IATA. J’ai aussi compris l’intérêt de lancer la requête en arrière-plan en voyant le globe continuer à tourner pendant la recherche.
