package com.example.springdatatp1;

import com.example.springdatatp1.enums.Genre;
import com.example.springdatatp1.model.Centre;
import com.example.springdatatp1.model.Etudiant;
import com.example.springdatatp1.repository.CentreRepository;
import com.example.springdatatp1.repository.EtudiantRepository;
import org.springframework.beans.factory.annotation.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringDataTp1Application implements CommandLineRunner {
    public static void main(String[] args) {
        SpringApplication.run(SpringDataTp1Application.class, args);
    }
    @Autowired
    EtudiantRepository etudiantRepository;

    @Autowired
    CentreRepository centreRepository;

    @Override
    public void run(String... args) throws Exception {
        Centre ct1= Centre.builder()
                .nom_centre("Emsi-Maarif")
                .adresse("Casa")
                .build();
        centreRepository.save(ct1);

        Centre ct2= Centre.builder()
                .nom_centre("Emsi-centre")
                .adresse("Casa")
                .build();
        centreRepository.save(ct2);

        Etudiant et1=Etudiant.builder()
                .nom("Adnani")
                .prenom("Morad")
                .genre(Genre.Homme)
                .centre(ct1)
                .build();
        etudiantRepository.save(et1);

        Etudiant et2=Etudiant.builder()
                .nom("deli")
                .prenom("Ali")
                .genre(Genre.Homme)
                .centre(ct1)
                .build();
        etudiantRepository.save(et2);

        Etudiant et3=Etudiant.builder()
                .nom("fila")
                .prenom("Asmaa")
                .genre(Genre.Femme)
                .centre(ct2)
                .build();
        etudiantRepository.save(et3);
    }
}
