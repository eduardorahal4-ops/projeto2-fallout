package org.example.falloutapi.service;


import org.example.falloutapi.model.Personagem;
import org.example.falloutapi.repository.PersonagemRepository;
import org.example.falloutapi.model.Personagem;
import org.example.falloutapi.repository.PersonagemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PersonagemService {

    private final PersonagemRepository personagemRepository;

    public PersonagemService(PersonagemRepository personagemRepository) {
        this.personagemRepository = personagemRepository;
    }

    public List<Personagem> listarTodos() {
        return personagemRepository.findAll();
    }

    public Optional<Personagem> buscarPorId(Long id) {
        return personagemRepository.findById(id);
    }

    public Personagem salvar(Personagem personagem) {
        return personagemRepository.save(personagem);
    }

    public Personagem atualizar(Long id, Personagem personagemAtualizado) {
        return personagemRepository.findById(id)
                .map(personagem -> {
                    personagem.setNome(personagemAtualizado.getNome());
                    personagem.setNivel(personagemAtualizado.getNivel());
                    personagem.setEspecialidade(personagemAtualizado.getEspecialidade());
                    personagem.setCaps(personagemAtualizado.getCaps());
                    personagem.setFaccao(personagemAtualizado.getFaccao());
                    personagem.setMissao(personagemAtualizado.getMissao());
                    return personagemRepository.save(personagem);
                })
                .orElseThrow(() -> new RuntimeException("Personagem não encontrado com id: " + id));
    }

    public void deletar(Long id) {
        if (!personagemRepository.existsById(id)) {
            throw new RuntimeException("Personagem não encontrado com id: " + id);
        }
        personagemRepository.deleteById(id);
    }
}
