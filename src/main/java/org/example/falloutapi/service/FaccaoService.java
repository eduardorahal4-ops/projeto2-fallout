package org.example.falloutapi.service;


import org.example.falloutapi.model.Faccao;
import org.example.falloutapi.repository.FaccaoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FaccaoService {

    private final FaccaoRepository faccaoRepository;

    public FaccaoService(FaccaoRepository faccaoRepository) {
        this.faccaoRepository = faccaoRepository;
    }

    public List<Faccao> listarTodas() {
        return faccaoRepository.findAll();
    }

    public Optional<Faccao> buscarPorId(Long id) {
        return faccaoRepository.findById(id);
    }

    public Faccao salvar(Faccao faccao) {
        return faccaoRepository.save(faccao);
    }

    public Faccao atualizar(Long id, Faccao faccaoAtualizada) {
        return faccaoRepository.findById(id)
                .map(faccao -> {
                    faccao.setNome(faccaoAtualizada.getNome());
                    faccao.setDescricao(faccaoAtualizada.getDescricao());
                    faccao.setIdeologia(faccaoAtualizada.getIdeologia());
                    return faccaoRepository.save(faccao);
                })
                .orElseThrow(() -> new RuntimeException("Facção não encontrada com id: " + id));
    }

    public void deletar(Long id) {
        if (!faccaoRepository.existsById(id)) {
            throw new RuntimeException("Facção não encontrada com id: " + id);
        }
        faccaoRepository.deleteById(id);
    }
}
