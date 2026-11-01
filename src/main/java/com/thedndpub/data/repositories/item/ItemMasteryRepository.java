package com.thedndpub.data.repositories.item;

import com.thedndpub.data.dto.item.ItemMasteryRecord;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Repository;
import tools.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Repository
public class ItemMasteryRepository {
    private final List<ItemMasteryRecord> masteries;

    public ItemMasteryRepository(
            ObjectMapper objectMapper,
            @Value("${dndpub.equipment.item-masteries:classpath:normalized/equipment/item-masteries.json}")
            Resource dataset) {
        this.masteries = load(objectMapper, dataset);
    }

    public List<ItemMasteryRecord> findAll() {
        return masteries;
    }

    private static List<ItemMasteryRecord> load(ObjectMapper objectMapper, Resource dataset) {
        try (InputStream input = dataset.getInputStream()) {
            ItemMasteryRecord[] parsed = objectMapper.readValue(input, ItemMasteryRecord[].class);
            if (parsed == null || parsed.length != 8) {
                throw new IllegalArgumentException("The Item Mastery dataset must contain exactly 8 records");
            }
            List<ItemMasteryRecord> records = List.of(parsed);
            Set<String> ids = new HashSet<>();
            for (ItemMasteryRecord mastery : records) {
                if (!ids.add(mastery.id())) {
                    throw new IllegalStateException("Duplicate Item Mastery id '" + mastery.id() + "'");
                }
            }
            return records;
        } catch (Exception exception) {
            throw new IllegalStateException(
                    "Unable to load Item Mastery dataset from " + dataset.getDescription(), exception);
        }
    }
}
