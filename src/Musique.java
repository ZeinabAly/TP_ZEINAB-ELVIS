public class Musique {
    private String titre;
	private String visuel;
	private int duree;
	private int tempo;
	private String style;
	
	public Musique(String titre, String visuel, int duree, int tempo,String style) {
		this.titre = titre;
		this.visuel = visuel;
		this.duree=duree;
		this.tempo=tempo;
		this.style=style;
		
	}
	
	public String getTitre() {
		return titre;
	}
	public void setTitre(String titre) {
		this.titre=titre;
	}
	public String getVisuel() {
		return visuel;
	}
	public void setVisuel(String visuel) {
		this.visuel=visuel;
	}
	public int getDuree() {
		return duree;
	}
	public void setDuree(int duree) {
		this.duree=duree;
	}
	public int getTempo() {
		return tempo;
	}
	public void setTemp(int tempo) {
		this.tempo=tempo;
	}
	public String getStyle() {
		return style;
	}
	public void setStyle(String style) {
		this.style=style;
	}
}
