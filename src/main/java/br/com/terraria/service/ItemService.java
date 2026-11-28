package br.com.terraria.service;

import br.com.terraria.model.Item;
import br.com.terraria.repository.ItemRepository;
import org.springframework.stereotype.Service;

@Service
public class ItemService extends CrudService<Item> {
    public ItemService(ItemRepository repository) { super(repository); }
}
