package com.example.springdatatp1.DTO;

import com.example.springdatatp1.enums.Genre;

public record EtudiantDTO (
        String nom,
        String prenom,
        Genre genre,
        Long centreId
){ }