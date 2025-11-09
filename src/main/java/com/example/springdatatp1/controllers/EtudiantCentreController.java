package com.example.springdatatp1.controllers;

import com.example.springdatatp1.DTO.EtudiantDTO;
import com.example.springdatatp1.model.Centre;
import com.example.springdatatp1.model.Etudiant;
import com.example.springdatatp1.services.CentreService;
import com.example.springdatatp1.services.EtudiantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.*;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class EtudiantCentreController {
    @Autowired
    EtudiantService etudiantService;
    @Autowired
    CentreService centreService;


    @QueryMapping
    public List<Centre> centres(){
        return centreService.centres();
    }
    @QueryMapping
    public List<Etudiant>listEtudiants(){
        return etudiantService.getStudents();
    }
    @QueryMapping
    public Centre getCentreById(@Argument Long id){
        return centreService.getCentre(id);
    }
    @QueryMapping
    public Etudiant getEtudiant(@Argument Long id){
        return etudiantService.getEtudiant(id);
    }
    @MutationMapping
    public Etudiant addEtudiant(@Argument EtudiantDTO etudiantDTO) {
        return etudiantService.addEtudiant(etudiantDTO);
    }
    @MutationMapping
    public String deleteEtudiant(@Argument Long id){
        return etudiantService.deleteEtudiant(id);
    }
    @MutationMapping
    public Etudiant updateEtudiant(@Argument Long id,@Argument EtudiantDTO etudiantDTO){
        return etudiantService.updateEtudiant(id,etudiantDTO);
    }
}
