package com.thedndpub.data.repositories.item;

import com.thedndpub.data.dto.item.ItemPropertyRecord;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Repository;
import tools.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Repository
public class ItemPropertyRepository {
    private final List<ItemPropertyRecord> properties;

    public ItemPropertyRepository(
            ObjectMapper objectMapper,
            @Value("${dndpub.equipment.item-properties:classpath:normalized/equipment/item-properties.json}")
            Resource dataset) {
        this.properties = load(objectMapper, dataset);
    }

    public List<ItemPropertyRecord> findAll() {
        return properties;
    }

    private static List<ItemPropertyRecord> load(ObjectMapper objectMapper, Resource dataset) {
        try (InputStream input = dataset.getInputStream()) {
            ItemPropertyRecord[] parsed = objectMapper.readValue(input, ItemPropertyRecord[].class);
            if (parsed == null || parsed.length != 25) {
                throw new IllegalArgumentException("The Item Property dataset must contain exactly 25 records");
            }
            List<ItemPropertyRecord> records = List.of(parsed);
            Set<String> ids = new HashSet<>();
            for (ItemPropertyRecord property : records) {
                if (!ids.add(property.id())) {
                    throw new IllegalStateException("Duplicate Item Property id '" + property.id() + "'");
                }
            }
            return records;
        } catch (Exception exception) {
            throw new IllegalStateException(
                    "Unable to load Item Property dataset from " + dataset.getDescription(), exception);
        }
    }
}
