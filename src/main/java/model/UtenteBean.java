package model;

public class UtenteBean {
    private String nome;
    private int rank;
    private boolean admin;

    public UtenteBean(String nome, int rank, boolean admin) {
        this.nome = nome;
        this.rank = rank;
        this.admin = admin;
    }



    public UtenteBean() {
    }

    public boolean isAdmin() {
        return admin;
    }

    public void setAdmin(boolean admin) {
        this.admin = admin;
    }
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getRank() {
        return rank;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }

    public void livelloPlus(){ this.rank++; }

}
