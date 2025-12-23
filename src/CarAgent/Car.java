/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package CarAgent;

/**
 *
 * @author Montaha
 */
public class Car {
    private int id;
    private String marque;
    private String model;
    private int prix;
    private int disponibilité;
    private static int nb;

    public Car(int id, String marque, String model,int disp) {
        this.id = id;
        this.marque = marque;
        this.model = model;
        this.disponibilité = disp;
        nb++;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    public String getMarque() {
        return marque;
    }
    public void setMarque(String marque) {
        this.marque = marque;
    }
    public String getModel() {
        return model;
    }
    public void setModel(String model) {
        this.model = model;
    }
    public int getDisponibilite() {
        return disponibilité;
    }
    public void setDisponibilite(int disponibilite) {
        this.disponibilité=disponibilite;
    }
    public int getPrix() {
        return prix;
    }
    public void setPrix(int prix) {
        this.prix = prix;
    }

}
