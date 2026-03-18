package com.example.examenollama.repository;

import com.example.examenollama.model.Item;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ItemRepository extends MongoRepository<Item, String> {
    public Optional<Item> findById(String id);

    public  Optional<Item> findByCategory(String category);
}
