package com.mercado.libre.demo;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mercado.libre.demo.model.Item;
import com.mercado.libre.demo.repository.ItemRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class ItemRepositoryTest {

    private ItemRepository itemRepository;
    private File tempFile;

    @BeforeEach
    void setUp() throws IOException {
        // Create a temporary file for testing
        tempFile = File.createTempFile("items", ".json");
        tempFile.deleteOnExit();

        // Override repository with test file path
        itemRepository = new ItemRepository() {
            @Override
            public List<Item> findAll() throws IOException {
                if (!tempFile.exists()) {
                    return List.of();
                }
                return new ObjectMapper().readValue(tempFile, new com.fasterxml.jackson.core.type.TypeReference<List<Item>>() {});
            }

            @Override
            public void saveAll(List<Item> items) throws IOException {
                new ObjectMapper().writerWithDefaultPrettyPrinter().writeValue(tempFile, items);
            }
        };
    }

    @Test
    void testSaveAndFindAll() throws IOException {
        // Arrange
        Item item1 = new Item();
        item1.setId("1");
        item1.setName("Laptop");

        Item item2 = new Item();
        item2.setId("2");
        item2.setName("Phone");

        List<Item> items = List.of(item1, item2);

        // Act
        itemRepository.saveAll(items);
        List<Item> result = itemRepository.findAll();

        // Assert
        assertEquals(2, result.size());
        assertEquals("Laptop", result.get(0).getName());
        assertEquals("Phone", result.get(1).getName());
    }

    @Test
    void testFindById_Found() throws IOException {
        // Arrange
        Item item = new Item();
        item.setId("123");
        item.setName("Tablet");
        itemRepository.saveAll(List.of(item));

        // Act
        Optional<Item> result = itemRepository.findById("123");

        // Assert
        assertTrue(result.isPresent());
        assertEquals("Tablet", result.get().getName());
    }

    @Test
    void testFindById_NotFound() throws IOException {
        // Arrange
        Item item = new Item();
        item.setId("1");
        item.setName("Laptop");
        itemRepository.saveAll(List.of(item));

        // Act
        Optional<Item> result = itemRepository.findById("999");

        // Assert
        assertTrue(result.isEmpty());
    }

    @Test
    void testFindAll_WhenFileDoesNotExist() throws IOException {
        // Arrange
        Files.deleteIfExists(tempFile.toPath());

        // Act
        List<Item> result = itemRepository.findAll();

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }
}