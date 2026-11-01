package com.thedndpub.data.controllers.item;

import com.thedndpub.data.dto.item.ItemPropertyRecord;
import com.thedndpub.data.services.item.ItemPropertyService;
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
@RequestMapping("/api/item-properties")
@Tag(name = "Item Properties", description = "Canonical weapon properties")
public class ItemPropertyController {
    private final ItemPropertyService service;

    public ItemPropertyController(ItemPropertyService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Get all Item Properties")
    @ApiResponse(responseCode = "200", description = "Properties in normalized dataset order")
    public List<ItemPropertyRecord> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get an Item Property by its exact identifier")
    public ItemPropertyRecord getById(@Parameter(description = "Exact Item Property identifier") @PathVariable String id) {
        return service.getById(id).orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Item Property not found: " + id));
    }

    @GetMapping("/name/{name}")
    @Operation(summary = "Get Item Properties by exact name")
    public List<ItemPropertyRecord> getByName(@Parameter(description = "Exact property name") @PathVariable String name) {
        return service.getByName(name);
    }
}
