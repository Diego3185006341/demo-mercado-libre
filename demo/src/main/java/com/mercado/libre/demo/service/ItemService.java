package com.mercado.libre.demo.service;

import com.mercado.libre.demo.model.Item;
import com.mercado.libre.demo.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
public class ItemService {

    private final ItemRepository itemRepository;

    @Autowired
    public ItemService(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    public List<Item> getAllItems() throws IOException {
        return itemRepository.findAll();
    }

    public Optional<Item> getItemById(String id) throws IOException {
        return itemRepository.findById(id);
    }
}
