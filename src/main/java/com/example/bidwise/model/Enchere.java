package com.example.bidwise.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Document(collection = "encheres")
public class Enchere {

    @Id
    private String id;

    private String produitId;           
    private String utilisateurId;       
    private LocalDateTime debutLe;      
    private double prixDeReserve;    
    private String leaderUtilisateurId; 

    private StatutEnchere statut;       
    private double incrementMinimal;    
}
