package ricks.springframework.orderapp.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ricks.springframework.orderapp.model.Item;
import ricks.springframework.orderapp.repositories.ItemRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;

    @Override
    public Optional<Item> getItemById(UUID id) {
        return itemRepository.findById(id);
    }

    @Override
    public List<Item> listAllItems() {
        return itemRepository.findAll();
    }

    @Override
    public Item saveNewItem(Item item) {
        return itemRepository.save(item);
    }
}
