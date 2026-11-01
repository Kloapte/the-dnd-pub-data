package com.thedndpub.data.controllers.item;

import com.thedndpub.data.dto.item.ItemMasteryRecord;
import com.thedndpub.data.services.item.ItemMasteryService;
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
@RequestMapping("/api/item-masteries")
@Tag(name = "Item Masteries", description = "Canonical weapon mastery definitions")
public class ItemMasteryController {
    private final ItemMasteryService service;

    public ItemMasteryController(ItemMasteryService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Get all Item Masteries")
    @ApiResponse(responseCode = "200", description = "Masteries in normalized dataset order")
    public List<ItemMasteryRecord> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get an Item Mastery by its exact identifier")
    public ItemMasteryRecord getById(@Parameter(description = "Exact Item Mastery identifier") @PathVariable String id) {
        return service.getById(id).orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Item Mastery not found: " + id));
    }

    @GetMapping("/name/{name}")
    @Operation(summary = "Get Item Masteries by exact name")
    public List<ItemMasteryRecord> getByName(@Parameter(description = "Exact mastery name") @PathVariable String name) {
        return service.getByName(name);
    }
}
