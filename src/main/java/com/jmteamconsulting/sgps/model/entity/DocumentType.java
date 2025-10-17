package com.jmteamconsulting.sgps.model.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity(name = "DocumentType")
@Table(name = "document_types")
public class DocumentType {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name = "id")
    Long id;

    @OneToMany(mappedBy = "documentType", cascade = CascadeType.ALL, orphanRemoval = true)
    List<Document> documents;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    Country country;

    @Column(name = "number", unique = true, nullable = false)
    String number;

    public DocumentType () {

    }

    public DocumentType(Country country, String number) {
        this.country = country;
        this.number = number;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<Document> getDocuments() {
        return documents;
    }

    public String getNumber() {
        return number;
    }

    public Country getCountry() {
        return country;
    }

    public void setCountry(Country country) {
        this.country = country;
    }

    public void setNumber(String number) {
        this.number = number;
    }
}
