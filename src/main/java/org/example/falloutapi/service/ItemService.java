package org.example.falloutapi.service;


import org.example.falloutapi.model.Item;
import org.example.falloutapi.repository.ItemRepository;
import org.example.falloutapi.model.Item;
import org.example.falloutapi.repository.ItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ItemService {

    private final ItemRepository itemRepository;

    public ItemService(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    public List<Item> listarTodos() {
        return itemRepository.findAll();
    }

    public Optional<Item> buscarPorId(Long id) {
        return itemRepository.findById(id);
    }

    public Item salvar(Item item) {
        return itemRepository.save(item);
    }

    public Item atualizar(Long id, Item itemAtualizado) {
        return itemRepository.findById(id)
                .map(item -> {
                    item.setNome(itemAtualizado.getNome());
                    item.setTipo(itemAtualizado.getTipo());
                    item.setDano(itemAtualizado.getDano());
                    item.setValorCaps(itemAtualizado.getValorCaps());
                    item.setPersonagem(itemAtualizado.getPersonagem());
                    return itemRepository.save(item);
                })
                .orElseThrow(() -> new RuntimeException("Item não encontrado com id: " + id));
    }

    public void deletar(Long id) {
        if (!itemRepository.existsById(id)) {
            throw new RuntimeException("Item não encontrado com id: " + id);
        }
        itemRepository.deleteById(id);
    }
}
