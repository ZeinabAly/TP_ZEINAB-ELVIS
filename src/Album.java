
import java.util.ArrayList;

public class Album {
    private String titre;
    private Artiste artiste;
    ArrayList<Musique> musiques;

    public Album(String titre, Artiste artiste, ArrayList<Musique> musiques){
        this.titre = titre;
        this.artiste = artiste;
        this.musiques = musiques;
    }

    public String getTitre(){return this.titre;}
    public void setTitre(String titre){this.titre = titre;}
    public Artiste getArtiste(){return this.artiste;}
    public void setArtiste(Artiste artiste){this.artiste = artiste;}
    public ArrayList<Musique> getMusiques(){return this.musiques;}
    public void setMusiques(ArrayList<Musique> musiques){this.musiques = musiques;}
}
