package ru.tech.adapter.persistence.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "banks")
public class BankEntity {

    @Id
    private String bik;
    private String name;

    public BankEntity() {}

    public BankEntity(String bik, String name) {
        this.bik = bik;
        this.name = name;
    }

    public String getBik() { return bik; }
    public void setBik(String bik) { this.bik = bik; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
