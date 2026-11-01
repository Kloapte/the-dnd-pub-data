package com.thedndpub.data.repositories.item;

import com.thedndpub.data.dto.item.ItemRecord;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Repository;
import tools.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Repository
public class ItemRepository {
    private final List<ItemRecord> items;

    public ItemRepository(
            ObjectMapper objectMapper,
            @Value("${dndpub.equipment.items:classpath:normalized/equipment/items.json}") Resource dataset) {
        this.items = load(objectMapper, dataset);
    }

    public List<ItemRecord> findAll() {
        return items;
    }

    private static List<ItemRecord> load(ObjectMapper objectMapper, Resource dataset) {
        try (InputStream input = dataset.getInputStream()) {
            ItemRecord[] parsed = objectMapper.readValue(input, ItemRecord[].class);
            if (parsed == null || parsed.length != 636) {
                throw new IllegalArgumentException("The Item dataset must contain exactly 636 Items");
            }
            List<ItemRecord> records = List.of(parsed);
            Set<String> ids = new HashSet<>();
            for (ItemRecord item : records) {
                if (!ids.add(item.id())) {
                    throw new IllegalStateException("Duplicate Item id '" + item.id() + "'");
                }
            }
            return records;
        } catch (Exception exception) {
            throw new IllegalStateException("Unable to load Item dataset from " + dataset.getDescription(), exception);
        }
    }
}
