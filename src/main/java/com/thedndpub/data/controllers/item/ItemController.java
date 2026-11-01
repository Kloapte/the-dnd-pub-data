package com.thedndpub.data.controllers.item;

import com.thedndpub.data.dto.item.ItemRecord;
import com.thedndpub.data.services.item.ItemService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/items")
@Tag(name = "Items", description = "Foundational canonical equipment items")
public class ItemController {
    private final ItemService service;

    public ItemController(ItemService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Get all equipment items")
    @ApiResponse(responseCode = "200", description = "Items in normalized dataset order")
    public List<ItemRecord> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get an item by its exact identifier")
    @ApiResponse(responseCode = "404", description = "No item has this identifier")
    public ItemRecord getById(@Parameter(description = "Exact item identifier") @PathVariable String id) {
        return service.getById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Item not found: " + id));
    }

    @GetMapping("/name/{name}")
    @Operation(summary = "Get items by exact name")
    public List<ItemRecord> getByName(@Parameter(description = "Exact item name") @PathVariable String name) {
        return service.getByName(name);
    }
}
