package model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;

public class Monster {
    private boolean alive;
    private int id_monster;
    private String nome;
    private int livello;
    private String descrizione;
    private String immagine;
    private int hp;
    private int maxHp;
    private int attacco;
    private int difesa;
    private List<Mossa> mosse;
    private HashMap<String,Boolean> effettiStato;

    public Monster(int id_monster, int livello, String descrizione, String immagine, int hp, int attacco, int difesa, String nome) {
        this.id_monster = id_monster;
        this.livello = livello;
        this.descrizione = descrizione;
        this.immagine = immagine;
        this.nome = nome;
        this.maxHp = hp;
        this.hp = hp;
        this.attacco = attacco;
        this.difesa = difesa;
        this.mosse = new ArrayList<>();
        this.effettiStato = new HashMap<>();
        this.alive = true;
    }

    public Monster() {
        this.mosse = new ArrayList<>();
        this.effettiStato = new HashMap<>();
        this.alive = true;
    }


    public HashMap<String, Boolean> getEffettiStato() {
        return effettiStato;
    }

    public void setEffettiStato(HashMap<String, Boolean> effettiStato) {
        this.effettiStato = effettiStato;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void addMossa(Mossa mossa){
        this.mosse.add(mossa);
    }

    public int getId_monster() {
        return id_monster;
    }

    public void setId_monster(int id_monster) {
        this.id_monster = id_monster;
    }

    public int getLivello() {
        return livello;
    }

    public void setLivello(int livello) {
        this.livello = livello;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public String getImmagine() {
        return immagine;
    }

    public void setImmagine(String immagine) {
        this.immagine = immagine;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public int getAttacco() {
        return attacco;
    }

    public void setAttacco(int attacco) {
        this.attacco = attacco;
    }

    public int getDifesa() {
        return difesa;
    }

    public void setDifesa(int difesa) {
        this.difesa = difesa;
    }

    public void addStato(String stato){
        effettiStato.put(stato,true);
    }
    public void removeStato(String stato){
        effettiStato.remove(stato);
    }

    public boolean isAlive() {
        return this.alive;
    }

    public void setAlive(boolean alive) {
        this.alive = alive;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public void setMaxHp(int maxHp) {
        this.maxHp = maxHp;
    }

    public List<Mossa> getMosse() {
        return mosse;
    }
    public Mossa getMossaByIndex(int n){
        return mosse.get(n);
    }
    public void setMossaByIndex(int n,Mossa mossa){
        mosse.set(n, mossa);
    }

    public void setMosse(List<Mossa> mosse) {
        this.mosse = mosse;
    }


    public void getDamage(int damage){
        if(effettiStato.getOrDefault("Debole",false)){
            damage = damage*2;
        }
        if(effettiStato.getOrDefault("Resistente",false)){
            damage = (int) (damage/2);
        }
        if(effettiStato.getOrDefault("Protetto",false)){
            damage = (int) (damage * 0.2);
            this.removeStato("Protetto");
        }
        int newHp = this.getHp() - ((int)(damage/difesa));
        if(newHp<=0){
            this.hp = 0;
            this.setAlive(false);
            return;
        }else {
            this.hp = newHp;
            return;
        }

    }

    public int usaMossa(int n_mossa, Monster enemy){
        Mossa mossa = mosse.get(n_mossa);
        if(mossa.getTipo().equals("Damage")){
            Random rand = new Random();
            double roll = 0.8 + (rand.nextDouble() * 0.4);
            int damage =(int) (this.getAttacco()*mossa.getDanno() * roll);
            if(effettiStato.getOrDefault("Potenziato",false)){
                damage = damage*2;
            }
            if(effettiStato.getOrDefault("Depotenziato",false)){
                damage = (int) damage/2;
            }
            if(!(mossa.getStato_subito().equals("/"))) {
                this.addStato(mossa.getStato_subito());
            }
            if(!(mossa.getStato_inflitto().equals("/"))) {
                enemy.addStato(mossa.getStato_inflitto());
            }
            return damage;
        } else if (mossa.getTipo().equals("Heal")){
            int heal = mossa.getDanno();
            if(effettiStato.getOrDefault("Benedetto",false)){
                heal = heal*2;
            }
            if(effettiStato.getOrDefault("Avvelenato",false)){
                heal = (int) heal/2;
            }
            int newHp = this.getHp() + heal;
            if(newHp>maxHp){
                newHp=maxHp;
            }
            this.setHp(newHp);
            if(!(mossa.getStato_subito().equals("/"))) {
                this.addStato(mossa.getStato_subito());
            }
            if(!(mossa.getStato_inflitto().equals("/"))) {
                enemy.addStato(mossa.getStato_inflitto());
            }

            return 0;
        } else if (mossa.getTipo().equals("Mixed")){
            Random rand = new Random();
            double roll = 0.8 + (rand.nextDouble() * 0.2);
            int damage =(int) (this.getAttacco()*mossa.getDanno() * roll);
            if(effettiStato.getOrDefault("Potenziato",false)){
                damage = damage*2;
            }
            if(effettiStato.getOrDefault("Depotenziato",false)){
                damage = (int) damage/2;
            }
            int heal = (int) ((this.maxHp * 0.05) * (this.livello / 2));
            if(effettiStato.getOrDefault("Benedetto",false)){
                heal = heal*2;
            }
            if(effettiStato.getOrDefault("Avvelenato",false)){
                heal = (int) heal/2;
            }
            int newHp = this.getHp() + heal;
            if(newHp>maxHp){
                newHp=maxHp;
            }
            this.setHp(newHp);
            if(!(mossa.getStato_subito().equals("/"))) {
                this.addStato(mossa.getStato_subito());
            }
            if(!(mossa.getStato_inflitto().equals("/"))) {
                enemy.addStato(mossa.getStato_inflitto());
            }
            return damage;
        }
        return 0;
    }

    public void endTurnActivated(){
        if(effettiStato.getOrDefault("Medicato",false)){
           this.removeStato("Bruciato");
           this.removeStato("Medicato");
            int heal = (int) ((this.maxHp * 0.1));
            int newHp = this.getHp() + heal;
            if(newHp>maxHp){
                newHp=maxHp;
            }
            this.setHp(newHp);
        }
        if(effettiStato.getOrDefault("Bruciato",false)){
           int damage = (int) (maxHp*0.10);
            int newHp = this.getHp() - damage;
            if(newHp<=0){
                this.hp = 0;
                this.setAlive(false);
                return;
            }else {
                this.hp = newHp;
            }
        }
        if(effettiStato.getOrDefault("Preparato",false)){
            this.addStato("Potenziato");
            this.removeStato("Preparato");
        }
        if(effettiStato.getOrDefault("Pulito",false)){
            this.effettiStato.clear();

        }
        return;
    }

}
