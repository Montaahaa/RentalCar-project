package CarAgent;

import java.time.LocalDate;

public class Rental {
    private int id;
    private LocalDate dateDeb;
    private LocalDate dateFin;
    private int carId;
    private int clientCin;

    // Default Constructor
    public Rental() {
    }

    // Parameterized Constructor
    public Rental(int id, LocalDate dateDeb, LocalDate dateFin, int carId, int clientCin) {
        this.id = id;
        this.dateDeb = dateDeb;
        this.dateFin = dateFin;
        this.carId = carId;
        this.clientCin = clientCin;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getDateDeb() {
        return dateDeb;
    }

    public void setDateDeb(LocalDate dateDeb) {
        this.dateDeb = dateDeb;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    public int getCarId() {
        return carId;
    }

    public void setCarId(int carId) {
        this.carId = carId;
    }

    public int getClientCin() {
        return clientCin;
    }

    public void setClientCin(int clientCin) {
        this.clientCin = clientCin;
    }

    // toString Method
    @Override
    public String toString() {
        return "Rental{" +
                "id=" + id +
                ", dateDeb=" + dateDeb +
                ", dateFin=" + dateFin +
                ", carId=" + carId +
                ", clientCin=" + clientCin +
                '}';
    }
}
