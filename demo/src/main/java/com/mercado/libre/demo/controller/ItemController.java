package com.mercado.libre.demo.controller;

import com.mercado.libre.demo.exception.ItemNotFoundException;
import com.mercado.libre.demo.model.Item;
import com.mercado.libre.demo.service.ItemService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/items")
@Tag(name = "Items", description = "Manage items in the catalog")
public class ItemController {

    private final ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @Operation(summary = "Get all items", description = "Returns the full list of items")
    @GetMapping("/AllItems")
    public List<Item> getAllItems() throws IOException {
        return itemService.getAllItems();
    }
    @Operation(summary = "Get item by ID", description = "Returns one item if it exists")
    @GetMapping("/{id}")
    public ResponseEntity<Item> getItemById(@PathVariable String id) throws IOException {
        return itemService.getItemById(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new ItemNotFoundException(id));
    }
}
