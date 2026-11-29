package org.example.falloutapi.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "tb_personagem")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Personagem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private Integer nivel;
    private String especialidade;
    private Integer caps;

    @ManyToOne
    @JoinColumn(name = "faccao_id")
    @JsonIgnoreProperties("personagens")
    private Faccao faccao;

    @ManyToOne
    @JoinColumn(name = "missao_id")
    @JsonIgnoreProperties("personagens")
    private Missao missao;

    @OneToMany(mappedBy = "personagem", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("personagem")
    private List<Item> itens;
}
