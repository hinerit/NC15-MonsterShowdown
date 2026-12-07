package model;

public class Boss extends Monster{
    private boolean sconfitto;

    public Boss(int id_monster, int livello, String descrizione, String immagine, int hp, int attacco, int difesa,String nome, boolean sconfitto) {
        super(id_monster, livello, descrizione, immagine, hp, attacco, difesa,nome);
        this.sconfitto = sconfitto;
    }

    public Boss() {
        super();
    }

    public boolean isSconfitto() {
        return sconfitto;
    }

    public void setSconfitto(boolean sconfitto) {
        this.sconfitto = sconfitto;
    }
}
