package org.example.falloutapi.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "tb_faccao")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Faccao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String descricao;
    private String ideologia;

    @OneToMany(mappedBy = "faccao")
    @JsonIgnore
    private List<Personagem> personagens;
}