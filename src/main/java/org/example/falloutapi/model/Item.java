package org.example.falloutapi.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tb_item")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String tipo;
    private Integer dano;
    private Integer valorCaps;

    @ManyToOne
    @JoinColumn(name = "personagem_id")
    @JsonIgnoreProperties({"itens", "faccao", "missao"})
    private Personagem personagem;
}
