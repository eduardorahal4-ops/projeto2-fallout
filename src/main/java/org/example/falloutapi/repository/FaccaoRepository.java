package org.example.falloutapi.repository;

import org.example.falloutapi.model.Faccao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FaccaoRepository extends JpaRepository<Faccao, Long> {
}
