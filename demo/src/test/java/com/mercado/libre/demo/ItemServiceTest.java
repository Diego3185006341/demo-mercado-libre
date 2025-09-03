package com.mercado.libre.demo;

import com.mercado.libre.demo.model.Item;
import com.mercado.libre.demo.repository.ItemRepository;
import com.mercado.libre.demo.service.ItemService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ItemServiceTest {

    @Mock
    private ItemRepository itemRepository;

    @InjectMocks
    private ItemService itemService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllItems() throws IOException {
        // Arrange
        Item item = new Item();
        item.setId("1");
        item.setName("Laptop");

        when(itemRepository.findAll()).thenReturn(List.of(item));

        // Act
        List<Item> result = itemService.getAllItems();

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Laptop", result.get(0).getName());
        verify(itemRepository, times(1)).findAll();
    }

    @Test
    void testGetItemById_Found() throws IOException {
        // Arrange
        Item item = new Item();
        item.setId("123");
        item.setName("Phone");

        when(itemRepository.findById("123")).thenReturn(Optional.of(item));

        // Act
        Optional<Item> result = itemService.getItemById("123");

        // Assert
        assertTrue(result.isPresent());
        assertEquals("Phone", result.get().getName());
        verify(itemRepository, times(1)).findById("123");
    }

    @Test
    void testGetItemById_NotFound() throws IOException {
        // Arrange
        when(itemRepository.findById("999")).thenReturn(Optional.empty());

        // Act
        Optional<Item> result = itemService.getItemById("999");

        // Assert
        assertTrue(result.isEmpty());
        verify(itemRepository, times(1)).findById("999");
    }
}