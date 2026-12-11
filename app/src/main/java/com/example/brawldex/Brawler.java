
package com.example.brawldex;

public class Brawler {

    // Atributs del Brawler
    private int id;
    private String nom;
    private String raresa;
    private String classe;
    private int vida;
    private String descripcio;
    private String imatge;
    private String web;
    private boolean favorit;

    // Constructor
    public Brawler(int id, String nom, String raresa, String classe,
                   int vida, String descripcio, String imatge,
                   String web, boolean favorit) {

        this.id = id;
        this.nom = nom;
        this.raresa = raresa;
        this.classe = classe;
        this.vida = vida;
        this.descripcio = descripcio;
        this.imatge = imatge;
        this.web = web;
        this.favorit = favorit;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getRaresa() {
        return raresa;
    }

    public String getClasse() {
        return classe;
    }

    public int getVida() {
        return vida;
    }

    public String getDescripcio() {
        return descripcio;
    }

    public String getImatge() {
        return imatge;
    }

    public String getWeb() {
        return web;
    }

    public boolean isFavorit() {
        return favorit;
    }

    // Modificar si el Brawler és favorit
    public void setFavorit(boolean favorit) {
        this.favorit = favorit;
    }
}
