package com.example.springdatatp1.mapper;

import com.example.springdatatp1.DTO.CentreDTO;
import com.example.springdatatp1.model.Centre;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class DtoToCentre {
    public void toCentre(Centre centre, CentreDTO dto) {
        BeanUtils.copyProperties(dto, centre);
    }
}
