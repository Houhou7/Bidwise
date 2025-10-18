package com.example.bidwise.model;

import java.time.LocalDate;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data
@Document(collection = "produits")
public class Produit {

    @Id
    private String id;

    private String nom;
    private String description;
    private double prixInitial; // starting price 
    private LocalDate dateAjout;

    private String vendeurId; 
}
