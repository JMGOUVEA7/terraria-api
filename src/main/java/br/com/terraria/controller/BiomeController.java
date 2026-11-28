package br.com.terraria.controller;

import br.com.terraria.model.Biome;
import br.com.terraria.service.BiomeService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/biomas")
public class BiomeController extends CrudController<Biome> {
    public BiomeController(BiomeService service) { super(service); }
}
