package org.example.falloutapi.service;


import org.example.falloutapi.model.Missao;
import org.example.falloutapi.repository.MissaoRepository;
import org.example.falloutapi.model.Missao;
import org.example.falloutapi.repository.MissaoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MissaoService {

    private final MissaoRepository missaoRepository;

    public MissaoService(MissaoRepository missaoRepository) {
        this.missaoRepository = missaoRepository;
    }

    public List<Missao> listarTodas() {
        return missaoRepository.findAll();
    }

    public Optional<Missao> buscarPorId(Long id) {
        return missaoRepository.findById(id);
    }

    public Missao salvar(Missao missao) {
        return missaoRepository.save(missao);
    }

    public Missao atualizar(Long id, Missao missaoAtualizada) {
        return missaoRepository.findById(id)
                .map(missao -> {
                    missao.setNome(missaoAtualizada.getNome());
                    missao.setDescricao(missaoAtualizada.getDescricao());
                    missao.setDificuldade(missaoAtualizada.getDificuldade());
                    missao.setRecompensaCaps(missaoAtualizada.getRecompensaCaps());
                    return missaoRepository.save(missao);
                })
                .orElseThrow(() -> new RuntimeException("Missão não encontrada com id: " + id));
    }

    public void deletar(Long id) {
        if (!missaoRepository.existsById(id)) {
            throw new RuntimeException("Missão não encontrada com id: " + id);
        }
        missaoRepository.deleteById(id);
    }
}
