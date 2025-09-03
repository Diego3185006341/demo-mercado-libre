package com.mercado.libre.demo.repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;

import com.mercado.libre.demo.model.Item;
import org.springframework.stereotype.Repository;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Repository
public class ItemRepository {

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final String filePath = "demo/data/items.json"; // Path to your JSON file

    public List<Item> findAll() throws IOException {
        File file = new File(filePath);
        if (!file.exists()) {
            return List.of();
        }
        return objectMapper.readValue(file, new TypeReference<List<Item>>() {});
    }

    public void saveAll(List<Item> items) throws IOException {
        objectMapper.writerWithDefaultPrettyPrinter().writeValue(new File(filePath), items);
    }

    public Optional<Item> findById(String id) throws IOException {
        List<Item> items = findAll();
        return items.stream()
                .filter(item -> item.getId().equals(id))
                .findFirst();
    }
}