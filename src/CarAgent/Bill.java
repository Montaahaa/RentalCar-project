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
public class Bill {
    private int id;
    private double totalamount;
    private String paymentmethod;
    public Bill() {

    }
    public Bill(int id, double totalamount, String paymentmethod) {
        this.id = id;
        this.totalamount = totalamount;
        this.paymentmethod = paymentmethod;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public double getTotalamount() {
        return totalamount;
    }
    public void setTotalamount(double totalamount) {
        this.totalamount = totalamount;
    }
    public String getPaymentmethod() {
        return paymentmethod;
    }
    public void setPaymentmethod(String paymentmethod) {
        this.paymentmethod = paymentmethod;
    }
    public void calculateBill() {

    }

}

