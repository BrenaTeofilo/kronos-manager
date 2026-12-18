package br.com.kronos.model;

import java.util.Date;

public class Access {
    private int id;
    private int userId;
    private Date dateTime;

    public Access() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public Date getDateTime() { return dateTime; }
    public void setDateTime(Date dateTime) { this.dateTime = dateTime; }
}
