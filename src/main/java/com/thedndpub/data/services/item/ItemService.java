package com.thedndpub.data.services.item;

import com.thedndpub.data.dto.item.ItemRecord;
import com.thedndpub.data.repositories.item.ItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ItemService {
    private final ItemRepository repository;

    public ItemService(ItemRepository repository) {
        this.repository = repository;
    }

    public List<ItemRecord> getAll() {
        return repository.findAll();
    }

    public Optional<ItemRecord> getById(String id) {
        return repository.findAll().stream().filter(item -> item.id().equals(id)).findFirst();
    }

    public List<ItemRecord> getByName(String name) {
        return repository.findAll().stream().filter(item -> item.name().equals(name)).toList();
    }
}
