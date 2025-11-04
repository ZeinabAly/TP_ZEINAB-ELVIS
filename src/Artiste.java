import java.util.ArrayList;
import java.util.Date;
public class Artiste extends User {

    
    public Artiste(String nom, String prenom, String adresse, Date dateN, float solde, String email, String password){
        super(nom, prenom, adresse, dateN, solde, email, password);
    }

    // doit contenir un tableau de Musique
    public Album creerAlbum(Album album){
        return album;
        
    }

    public Musique ajouterMusique(Musique musique){
        return musique;
    }

    public void recevoirPaiement(){
        super.setSolde(super.getSolde() + 0.05f);
    }

    
    
}
