package model;

public class Mossa {
    private int id_mossa;
    private String nome;
    private int danno;
    private String tipo;
    private String stato_inflitto;
    private String stato_subito;
    private String messaggio;

    public Mossa(int id_mossa, int danno, String tipo, String stato_inflitto, String stato_subito, String nome, String messaggio) {
        this.nome = nome;
        this.id_mossa = id_mossa;
        this.danno = danno;
        this.tipo = tipo;
        this.stato_inflitto = stato_inflitto;
        this.stato_subito = stato_subito;
        this.messaggio = messaggio;
    }

    public String getMessaggio() {
        return messaggio;
    }

    public void setMessaggio(String messaggio) {
        this.messaggio = messaggio;
    }

    public Mossa() {
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getId_mossa() {
        return id_mossa;
    }

    public void setId_mossa(int id_mossa) {
        this.id_mossa = id_mossa;
    }

    public int getDanno() {
        return danno;
    }

    public void setDanno(int danno) {
        this.danno = danno;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getStato_inflitto() {
        return stato_inflitto;
    }

    public void setStato_inflitto(String stato_inflitto) {
        this.stato_inflitto = stato_inflitto;
    }

    public String getStato_subito() {
        return stato_subito;
    }

    public void setStato_subito(String stato_subito) {
        this.stato_subito = stato_subito;
    }
}
