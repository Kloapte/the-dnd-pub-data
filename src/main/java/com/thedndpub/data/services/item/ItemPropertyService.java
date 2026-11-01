package com.thedndpub.data.services.item;

import com.thedndpub.data.dto.item.ItemPropertyRecord;
import com.thedndpub.data.repositories.item.ItemPropertyRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ItemPropertyService {
    private final ItemPropertyRepository repository;

    public ItemPropertyService(ItemPropertyRepository repository) {
        this.repository = repository;
    }

    public List<ItemPropertyRecord> getAll() {
        return repository.findAll();
    }

    public Optional<ItemPropertyRecord> getById(String id) {
        return repository.findAll().stream().filter(property -> property.id().equals(id)).findFirst();
    }

    public List<ItemPropertyRecord> getByName(String name) {
        return repository.findAll().stream().filter(property -> property.name().equals(name)).toList();
    }
}
