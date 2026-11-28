package br.com.terraria.controller;

import br.com.terraria.model.Item;
import br.com.terraria.service.ItemService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/itens")
public class ItemController extends CrudController<Item> {
    public ItemController(ItemService service) { super(service); }
}
