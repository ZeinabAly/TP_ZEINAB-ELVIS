import java.util.Date;
import java.util.ArrayList;

public class User{
    private String nom;
    private String prenom;
    private String adresse;
    private Date dateN;
    private String email;
    private String password;
    private float solde=10;
    private boolean isLoggedIn = false;
    private boolean ecouteMusique = false;

    public User(String nom, String prenom, String adresse, Date dateN, float solde, String email, String password){
        this.nom = nom;
        this.prenom = prenom;
        this.adresse = adresse;
        this.dateN = dateN;
        this.solde = solde;
        this.email = email;
        this.password = password;
    }

    public void setNom(String nom){this.nom = nom;}
    public String getNom(){return this.nom;}
    public void setPrenom(String prenom){this.prenom = prenom;}
    public String getPrenom(){return this.prenom;}
    public void setAdresse(String adresse){this.adresse = adresse;}
    public String getAdresse(){return this.adresse;}
    public void setDateN(Date dateN){this.dateN = dateN;}
    public Date getDateN(){return this.dateN;}
    public void setSolde(float solde){this.solde = solde;}
    public float getSolde(){return this.solde;}
    public void setEmail(String email){this.email = email;}
    public String getEmail(){return this.email;}
    public void setPassword(String password){this.password = password;}
    public String getPassword(){return this.password;}
    public boolean getEcouteMusique(){return this.ecouteMusique;}

    
    public Playlist creerPlaylist(ArrayList<Musique> musiques){
        return new Playlist(musiques);
    }

    public void ecouterMusique(Musique musique, String typeAbonnement){
        if (typeAbonnement == "premium"){
            this.depenserArgent(0.03f);
            System.out.println("Musique en cours de lecture : " + musique);
        }else if (typeAbonnement == "standard"){
            this.depenserArgent(0.02f);
            System.out.println("Musique en cours de lecture : " + musique);
        }else{
            System.out.println("Veuillez souscrire à un abonnement premium pour écouter cette musique.");
        }
        this.ecouteMusique = true;

        // DOIS DECLENCHER LE PAYEMENT DE L'ARTISTE CONCERNE
    }

    public void depenserArgent(float somme){
        if (this.solde >= somme){
            this.solde -= somme;
        }else{
            System.err.println("Solde insuffisant");
        }
    }

    public void login(String email, String password){
        if (this.email.equals(email) && this.password.equals(password)){
            System.out.println("Connexion réussie");
            this.isLoggedIn = true;
        }else{
            System.err.println("Email ou mot de passe incorrect");
        }
    }
    public void logout(){
        if(!this.isLoggedIn){
            System.err.println("Vous n'êtes pas connecté");
            return;
        }
        System.out.println("Déconnexion réussie");
    }

}