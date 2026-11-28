package br.com.terraria.repository;

import br.com.terraria.model.Biome;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BiomeRepository extends JpaRepository<Biome, Long> {
}
