package com.example.bidwise.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data  // Ya3mel kol shy wahdou getter , setter , toString , equals , hashcode 
@NoArgsConstructor  // yamel constructeur vide 
@AllArgsConstructor  // yamel constructeur b les attributs 
@Document(collection = "utilisateurs")  // yani ykoul ll MongoDB inou raw teb3a collection utilisateurs 
public class Utilisateur {

    @Id
    private String id;  // identifiant unique  automatiquement par MongoDB

    private String nom;
    private String email;
    private String telephone;
    private String motDePasse;
}
