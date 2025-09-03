package com.mercado.libre.demo;

import com.mercado.libre.demo.controller.ItemController;
import com.mercado.libre.demo.model.Item;
import com.mercado.libre.demo.service.ItemService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ItemControllerTest {

    @Mock
    private ItemService itemService;

    @InjectMocks
    private ItemController itemController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllItems_ReturnsListOfItems() throws IOException {
        // Arrange
        Item item = new Item();
        item.setId("1");
        item.setName("Laptop");
        when(itemService.getAllItems()).thenReturn(List.of(item));

        // Act
        List<Item> result = itemController.getAllItems();

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Laptop", result.get(0).getName());
        verify(itemService, times(1)).getAllItems();
    }

    @Test
    void testGetItemById_Found() throws IOException {
        // Arrange
        Item item = new Item();
        item.setId("1");
        item.setName("Phone");
        when(itemService.getItemById("1")).thenReturn(Optional.of(item));

        // Act
        ResponseEntity<Item> response = itemController.getItemById("1");

        // Assert
        assertEquals(200, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertEquals("Phone", response.getBody().getName());
        verify(itemService, times(1)).getItemById("1");
    }

    @Test
    void testGetItemById_NotFound() throws IOException {
        // Arrange
        when(itemService.getItemById("99")).thenReturn(Optional.empty());

        // Act
        ResponseEntity<Item> response = itemController.getItemById("99");

        // Assert
        assertEquals(404, response.getStatusCodeValue());
        assertNull(response.getBody());
        verify(itemService, times(1)).getItemById("99");
    }
}