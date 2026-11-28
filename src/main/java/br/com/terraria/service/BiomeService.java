package br.com.terraria.service;

import br.com.terraria.model.Biome;
import br.com.terraria.repository.BiomeRepository;
import org.springframework.stereotype.Service;

@Service
public class BiomeService extends CrudService<Biome> {
    public BiomeService(BiomeRepository repository) { super(repository); }
}
