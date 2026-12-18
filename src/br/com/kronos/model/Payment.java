package br.com.kronos.model;

import java.util.Date;

public class Payment {
    private int id;
    private int idUser;
    private double value;
    private Date datePayment;

    public Payment() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getIdUser() { return idUser; }
    public void setIdUser(int idUser) { this.idUser = idUser; }

    public double getValue() { return value; }
    public void setValue(double value) { this.value = value; }

    public Date getDatePayment() { return datePayment; }
    public void setDatePayment(Date datePayment) { this.datePayment = datePayment; }
}
