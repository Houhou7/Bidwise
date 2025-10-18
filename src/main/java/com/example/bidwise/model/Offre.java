package com.example.bidwise.model;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data
@Document(collection = "offres")
public class Offre {

    @Id
    private String id;

    private String enchereId;        
    private String encherisseurId; // ili 3te loffre  
    private double montant;          
    private LocalDateTime creeLe;    
    private StatutOffre statut;      
}
