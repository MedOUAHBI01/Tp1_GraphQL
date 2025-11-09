package com.example.springdatatp1.services;

import com.example.springdatatp1.mapper.DtoToCentre;
import com.example.springdatatp1.mapper.DtoToEtudiant;
import com.example.springdatatp1.model.Centre;
import com.example.springdatatp1.repository.CentreRepository;
import com.example.springdatatp1.repository.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CentreService {
    @Autowired
    DtoToCentre dtoToCentre;
    @Autowired
    CentreRepository centreRepository;


    public List<Centre> centres() {
        return centreRepository.findAll();
    }

    public Centre getCentre(Long id) {
        return centreRepository.findById(id).orElse(null);
    }
}
