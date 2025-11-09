package com.example.springdatatp1.mapper;

import com.example.springdatatp1.DTO.EtudiantDTO;
import com.example.springdatatp1.model.Centre;
import com.example.springdatatp1.model.Etudiant;
import com.example.springdatatp1.repository.CentreRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.Component;

@Component
public class DtoToEtudiant {
    @Autowired
    CentreRepository centreRepository;
    public void toEtudiant(Etudiant et, EtudiantDTO dto) {
        Centre centre= centreRepository.findById(dto.centreId()).orElse(null);
        if (dto != null) {
            BeanUtils.copyProperties(dto,et);
            et.setCentre(centre);
        }
    }
}
