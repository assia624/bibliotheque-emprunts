package com.example.demo.service;

import com.example.demo.entity.Emprunt;

import java.util.List;

public interface IEmpruntService {

    Emprunt ajouterEmprunt(Long utilisateurId, Long livreId);

    List<Emprunt> getEmpruntsParUtilisateur(Long utilisateurId);

}
