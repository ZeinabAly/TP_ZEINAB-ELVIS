import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Bienvenue sur Spotizer !");
        // User user1 = new User("Doe", "John", "123 Main St", new java.util.Date(), 20.0f, "
        User user1 = new User("Doe", "John", "123 Main St", new java.util.Date(), 20.0f, "doe@gmail.com", "password123");

        Artiste artiste1 = new Artiste("Smith", "Jane", "456 Elm St", new java.util.Date(), 50.0f, "smith@mgmail.com", "securepass");

        // SE CONNECTER EN TANT QU'ARTISTE
        artiste1.login("smith@mgmail.com", "securepass");
        Musique musique1 = new Musique("Chanson 1", "visuel1.jpg", 210, 120, "Pop");
        Musique musique2 = new Musique("Chanson 2", "visuel2.jpg", 180, 130, "Rock");
        
        // AJOUTER DES MUSIQUES
        artiste1.ajouterMusique(musique2);
        artiste1.ajouterMusique(musique1);

        // CREER UN ALBUM
        ArrayList<Musique> musiques = new ArrayList<Musique>();
        musiques.add(musique1);
        musiques.add(musique2);

        Album album1 = new Album("Album 1", artiste1, musiques);

        // UTILISATEUR CREER UNE PLAYLIST
        user1.login("doe@gmail.com", "password123");
        user1.ecouterMusique(musique1, "premium");
        user1.creerPlaylist(musiques);

    }
}
