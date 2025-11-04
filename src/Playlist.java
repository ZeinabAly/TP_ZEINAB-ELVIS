import java.util.ArrayList;

public class Playlist {
    ArrayList<Musique> musiques;

    public Playlist(ArrayList<Musique> musiques){
        this.musiques = musiques;
    }

    public void ajouterMusique(Musique musique){
        this.musiques.add(musique);
    }

    public void supprimerMusique(Musique musique){
        this.musiques.remove(musique);
    }
}
