package br.com.kronos.model;

import java.util.Random;

public class User {
    private int id;
    private String name;
    private String telephone;
    private String address;
    private String type;
    private String accessPassword;
    private String plan;
    private String healthObservations;
    private String payStatus;

    public void generateStudentPassword() {
        Random rand = new Random();
        int num = 1000 + rand.nextInt(9000);
        this.accessPassword = String.valueOf(num);
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getAccessPassword() { return accessPassword; }
    public void setAccessPassword(String accessPassword) { this.accessPassword = accessPassword; }

    public String getPlan() { return plan; }
    public void setPlan(String plan) { this.plan = plan; }

    public String getHealthObservations() { return healthObservations; }
    public void setHealthObservations(String healthObservations) { this.healthObservations = healthObservations; }

    public String getPayStatus() { return payStatus; }
    public void setPayStatus(String payStatus) { this.payStatus = payStatus; }
}
