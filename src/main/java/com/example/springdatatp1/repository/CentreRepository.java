package com.example.springdatatp1.repository;

import com.example.springdatatp1.model.Centre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(path="centres")
public interface CentreRepository extends JpaRepository<Centre,Long> {
}
