package com.example.bidwise.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.bidwise.model.Utilisateur;
import com.example.bidwise.repository.UtilisateurRepository;


@Service
public class UtilisateurService {

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    public Utilisateur createUser(Utilisateur utilisateur) {
        return utilisateurRepository.save(utilisateur);
    }

  
    public List<Utilisateur> getAllUsers() {
        return utilisateurRepository.findAll();
    }

    
    public Optional<Utilisateur> getUserById(String id) {
        return utilisateurRepository.findById(id);
    }

  
    public void deleteUser(String id) {
        utilisateurRepository.deleteById(id);
    }
}
