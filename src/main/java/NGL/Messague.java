package NGL;

import java.time.LocalDate;

public class Messague {
    private User auteur;
    private int id;
    private String messague;
    private LocalDate creationDate;
    private boolean isConfidential;

    public Messague(User auteur ,int id, LocalDate creationDate,boolean isConfidential,String messague){

        this.auteur = auteur;
        this.id = id;
        this.creationDate = creationDate;
        this.isConfidential = isConfidential;
        this.messague = messague;

    }
    public int GetId(){
        return this.id;
    }
    public User GetAuteur(){
        return this.auteur;
    }
    public LocalDate GetCreationDate(){
        return this.creationDate;
    }
    public boolean GetConfidentiality(){
        return this.isConfidential;
    }
    public String getMessague(){
        return this.messague;
    }

}
