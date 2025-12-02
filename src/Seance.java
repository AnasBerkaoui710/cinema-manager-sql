public class Seance {
    private int id;
    private  int horaire;
    private String salle;
    private double capacite_max;
    private int film;
    public Seance(int id,int horraire,String salle,double capacite_max,int film){
       this.id=id;
        this.horaire=horraire;
        this.salle=salle;
        this.capacite_max=capacite_max;
        this.film=film;
    }

    public Seance(int horaire, String salle, double capacite_max, int film) {
        this.horaire = horaire;
        this.salle = salle;
        this.capacite_max = capacite_max;
        this.film = film;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getCapacite_max() {
        return capacite_max;
    }

    public void setCapacite_max(double capacite_max) {
        this.capacite_max = capacite_max;
    }

    public int getFilm() {
        return film;
    }

    public void setFilm(int film) {
        this.film = film;
    }

    public int getHorraire() {
        return horaire;
    }

    public void setHorraire(int horraire) {
        this.horaire = horraire;
    }

    public String getSalle() {
        return salle;
    }

    public void setSalle(String salle) {
        this.salle = salle;
    }
}

