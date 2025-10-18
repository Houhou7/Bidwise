package com.example.bidwise.model;



import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data
@Document(collection = "portefeuilles")
public class Portefeuille {

    @Id
    private String id;

    private String utilisateurId;   
    private double soldeTotal;     
    private double soldeBloque;    
    private double soldeDisponible; 
   
}
