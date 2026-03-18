package com.example.examenollama.service;

import com.example.examenollama.model.Item;
import com.example.examenollama.repository.ItemRepository;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ItemService {

    private final ItemRepository Itemrepo;
    private final ChatClient chatClient;

    public ItemService(ItemRepository Itemrepo,
                             ChatClient.Builder chatClientBuilder) {
        this.Itemrepo = Itemrepo;
        this.chatClient = chatClientBuilder.build();
    }
    public List<Item> listarTodosLosItems() {
        return Itemrepo.findAll();
    }

    public Item guardarItems(Item Item) {
        return Itemrepo.save(Item);
    }
    public List<Item> buscarItemPorId(String id) {
        if (id == null || id.isEmpty()) {
            return Itemrepo.findAll();
        }
        return Itemrepo.findById(id)
                .map(List::of)
                .orElse(List.of());
    }
    public Optional<Item> findByCategory(String category) {
        return Itemrepo.findByCategory(category);
    }
    public void borraritem(String id) {
        Itemrepo.deleteById(id);
    }
    public Item actualizarItem(String id, Item itemDetalles) {
        Item itemExistente = (Item) buscarItemPorId(id);

        if (itemExistente != null) {
            itemExistente.setTitle(itemDetalles.getTitle());
            itemExistente.setPrice(itemDetalles.getPrice());
            itemExistente.setDescription(itemDetalles.getDescription());
            itemExistente.setCategory(itemDetalles.getCategory());
            itemExistente.setImage(itemDetalles.getImage());
            itemExistente.setRate(itemDetalles.getRate());
            itemExistente.setCount(itemDetalles.getCount());
            itemExistente.setColor(itemDetalles.getColor());
            itemExistente.setEAN(itemDetalles.getEAN());
            itemExistente.setManufacturer(itemDetalles.getManufacturer());

            return guardarItems(itemExistente);
        }
        return null;
    }

}
