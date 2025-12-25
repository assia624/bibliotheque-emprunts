
package com.example.demo.service;
import com.example.demo.entity.Emprunt;
import com.example.demo.entity.Livre;
import com.example.demo.entity.Utilisateur;
import com.example.demo.repository.EmpruntRepository;
import com.example.demo.repository.LivreRepository;
import com.example.demo.repository.UtilisateurRepository;
import com.example.demo.service.IEmpruntService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;
import com.example.demo.entity.*;
import com.example.demo.repository.*;

import static com.example.demo.entity.Livre.StatutLivre;

@Service
@Transactional
public class EmpruntServiceImpl implements IEmpruntService {
    private final EmpruntRepository empruntRepo;
    private final LivreRepository livreRepo;
    private final UtilisateurRepository userRepo;

    public EmpruntServiceImpl(EmpruntRepository emprunt, LivreRepository livre, UtilisateurRepository utilisateur){
        this.empruntRepo=emprunt;
        this.livreRepo=livre;
        this.userRepo=utilisateur;
    }
    @Override
    public Emprunt ajouterEmprunt(Long uid, Long lid){
        Utilisateur u=userRepo.findById(uid).orElseThrow();
        Livre livre=livreRepo.findById(lid).orElseThrow();
        livre.setStatut(StatutLivre.EMPRUNTE);
        Emprunt emprunt=new Emprunt();
        emprunt.setUtilisateur(u);
        emprunt.setLivre(livre);
        emprunt.setDateEmprunt(LocalDate.now().atStartOfDay());
        emprunt.setDateEmprunt(LocalDate.now().plusDays(7).atStartOfDay());
        return empruntRepo.save(emprunt);
    }
    @Override
    public List<Emprunt> getEmpruntsParUtilisateur(Long uid){
        return empruntRepo.findByUtilisateurId(uid);
    }
}
