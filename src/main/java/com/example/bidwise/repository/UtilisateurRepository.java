package com.example.bidwise.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.bidwise.model.Utilisateur;

// remarque sghyrouna : Il contient déjà des fonctions toutes prêtes :

//save() → enregistrer ou modifier

//findAll() → afficher tous

//findById() → chercher un seul

//deleteById() → supprimer

public interface UtilisateurRepository extends MongoRepository<Utilisateur, String> {
    
}
