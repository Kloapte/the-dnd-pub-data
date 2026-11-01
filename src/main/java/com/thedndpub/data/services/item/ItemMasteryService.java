package com.thedndpub.data.services.item;

import com.thedndpub.data.dto.item.ItemMasteryRecord;
import com.thedndpub.data.repositories.item.ItemMasteryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ItemMasteryService {
    private final ItemMasteryRepository repository;

    public ItemMasteryService(ItemMasteryRepository repository) {
        this.repository = repository;
    }

    public List<ItemMasteryRecord> getAll() {
        return repository.findAll();
    }

    public Optional<ItemMasteryRecord> getById(String id) {
        return repository.findAll().stream().filter(mastery -> mastery.id().equals(id)).findFirst();
    }

    public List<ItemMasteryRecord> getByName(String name) {
        return repository.findAll().stream().filter(mastery -> mastery.name().equals(name)).toList();
    }
}
